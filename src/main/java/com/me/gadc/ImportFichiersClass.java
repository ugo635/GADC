package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.Methode;
import com.me.gadc.modeles.TypeRelation;

import java.io.File;
import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.*;

public class ImportFichiersClass implements StrategieImport {

    @Override
    public List<Classe> importation(List<File> fichiersSource) {

        List<Classe> classeImport = new ArrayList<>();

        // verification de la liste
        if (fichiersSource == null || fichiersSource.isEmpty()) {
            return classeImport;
        }

        for (File fichier : fichiersSource) {
            if (fichier == null || !fichier.getName().endsWith(".class")) {
                continue;
            }

            try {
                classeImport.add(importerClasse(fichier));
            } catch (Exception e) {
                System.err.println("Impossible de charger la classe : " + fichier);
                e.printStackTrace();
            }
        }
        return classeImport;
    }

    private Classe importerClasse(File fichier) throws IOException, ClassNotFoundException {
        Path chemin = fichier.toPath().toAbsolutePath().normalize();
        String nomInterne = lireNomInterne(chemin);
        Path cheminClasse = Path.of(nomInterne + ".class");
        if (!chemin.endsWith(cheminClasse)) {
            throw new IOException("Le fichier doit se trouver sous " + cheminClasse);
        }
        Path racine = chemin;
        for (int i = 0; i < cheminClasse.getNameCount(); i++) {
            racine = racine.getParent();
        }
        try (URLClassLoader loader = new URLClassLoader(new URL[]{racine.toUri().toURL()})) {
            Class<?> classeJava = Class.forName(nomInterne.replace('/', '.'), false, loader);

            return convertirClasse(classeJava, fichier.toString());
        }
    }

    public static Classe convertirClasse(Class<?> classeJava, String source) {
        Field[] champs = classeJava.getDeclaredFields();
        Map<String, Classe> attributs = new HashMap<>();
        for (Field champ : champs) {
            attributs.put(champ.getName(), typeDuModele(champ.getType()));
        }

        List<Methode> methodes = new ArrayList<>();
        for (Method methode : classeJava.getDeclaredMethods()) {
            List<Classe> parametres = new ArrayList<>();
            for (Class<?> type : methode.getParameterTypes()) {
                parametres.add(typeDuModele(type));
            }
            Classe retour = typeDuModele(methode.getReturnType());
            methodes.add(new Methode(methode.getName(), false, parametres, retour));
        }

        Classe classe = new Classe(classeJava.getSimpleName(), source, true, attributs, methodes);
        Class<?> parent = classeJava.getSuperclass();
        if (parent != null && parent != Object.class) {
            classe.ajouterRelation(TypeRelation.HERITAGE, parent.getSimpleName());
        }

        for (Class<?> contrat : classeJava.getInterfaces()) {
            if (classeJava.isInterface()) {
                classe.ajouterRelation(TypeRelation.HERITAGE, contrat.getSimpleName());
            } else {
                classe.ajouterRelation(TypeRelation.IMPLEMENTATION, contrat.getSimpleName());
            }
        }

        for (Field champ : champs) {
            if (Collection.class.isAssignableFrom(champ.getType())) {
                ajouterAssociationsCollection(classe, champ);
            }
        }
        return classe;
    }

    // Pour ArrayList<Observateur>, on ajoute une association vers Observateur.
    private static void ajouterAssociationsCollection(Classe classe, Field champ) {
        Type type;
        try {
            type = champ.getGenericType();
        } catch (TypeNotPresentException e) {
            return; // Le type appartient à une dépendance absente.
        }

        if (type instanceof ParameterizedType collection) {
            for (Type element : collection.getActualTypeArguments()) {
                if (element instanceof Class<?> cible) {
                    classe.ajouterAssociation(cible.getSimpleName());
                }
            }
        }
    }

    private static Classe typeDuModele(Class<?> type) {
        return new Classe(type.getSimpleName(), type.getCanonicalName(), true, Map.of(), List.of());
    }

    private String lireNomInterne(Path chemin) throws IOException {
        return ClassFile.of().parse(chemin).thisClass().asInternalName();
    }

}
