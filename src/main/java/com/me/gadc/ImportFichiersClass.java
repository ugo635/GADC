package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.Methode;

import java.io.File;
import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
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

    static Classe convertirClasse(Class<?> classeJava, String source) {
        Map<String, Classe> attributs = new HashMap<>();
        for (Field champ : classeJava.getDeclaredFields()) {
            attributs.put(champ.getName(), typeDuModele(champ.getType()));
        }

        List<Methode> methodes = new ArrayList<>();
        for (Method methode : classeJava.getMethods()) {
            List<Classe> parametres = Arrays.stream(methode.getParameterTypes())
                    .map(ImportFichiersClass::typeDuModele)
                    .toList();
            methodes.add(new Methode(methode.getName(), false, parametres, typeDuModele(methode.getReturnType())));
        }
        return new Classe(classeJava.getSimpleName(), source, true, attributs, methodes);
    }

    private static Classe typeDuModele(Class<?> type) {
        return new Classe(type.getSimpleName(), type.getCanonicalName(), true, Map.of(), List.of());
    }

    private String lireNomInterne(Path chemin) throws IOException {
        return ClassFile.of().parse(chemin).thisClass().asInternalName();
    }

    private String modificateurs(int acces) {
        StringBuilder sb = new StringBuilder();
        if (Modifier.isPublic(acces)){
            sb.append("public ");
        }
        if (Modifier.isPrivate(acces)){
            sb.append("private ");
        }
        if (Modifier.isProtected(acces)){
            sb.append("protected ");
        }
        if (Modifier.isStatic(acces)){
            sb.append("static ");
        }
        if (Modifier.isFinal(acces)){
            sb.append("final ");
        }
        if (Modifier.isAbstract(acces)){
            sb.append("abstract ");
        }
        return sb.toString().trim();
    }

}
