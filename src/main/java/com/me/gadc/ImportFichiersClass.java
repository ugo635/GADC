package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.Methode;

import java.io.File;
import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.*;

public class ImportFichiersClass implements StrategieImport {

    @Override
    public List<Classe> importation(List<File> fichiersSource) {

        List<Classe> classeImport = new ArrayList<>();

        Map<String,Classe> attributs= new HashMap<>();
        // verification de la liste
        if (fichiersSource == null || fichiersSource.isEmpty()) {
            return classeImport;
        }

        for (File fichier : fichiersSource) {
            if (fichier == null || !fichier.getName().endsWith(".class")) {
                continue;
            }

            try {
                classeImport.add(importerClasse(fichier, attributs));
            } catch (Exception e) {
                System.err.println("Impossible de charger la classe : " + fichier);
                e.printStackTrace();
            }
        }
        return classeImport;
    }

    private Classe importerClasse(File fichier, Map<String, Classe> attributs) throws IOException, ClassNotFoundException {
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

            //recuperation du nom
            String nom = classeJava.getSimpleName();
            //recupération attributs
            for (Field f: classeJava.getDeclaredFields()) {
                String nomAttr = f.getName();
                Classe classe =new Classe(nom , "", true, Map.of(), List.of());
                attributs.put(nomAttr ,classe );
                System.out.println("TEST ATTRIBUTS: " + nomAttr) ;
            }
            //recupération methodes
            for (Method m : classeJava.getMethods()) {
                List<Type> params = Arrays.asList(m.getGenericParameterTypes());
                List<Classe> paramsC = params.stream()
                        .map(Type::getClass)
                        .map(classe -> new Classe(classe.getSimpleName(), classe.getCanonicalName(), true, Map.of(), List.of()))
                        .toList();

                Class<?> returnType = m.getReturnType();
                Classe retour = new Classe(returnType.getSimpleName(), returnType.getCanonicalName(), true, Map.of(), List.of());
                Methode method = new Methode(m.getName(),false, paramsC, retour);
            }

            return new Classe(nom, fichier.toString(), true, attributs, List.of());
        }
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
