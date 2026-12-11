package com.me.gadc;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.*;

public class ImportFichiersClass implements StrategieImport {

    @Override
    public List<Classe> importation(List<File> fichiersSource) {

        List<Classe> classeImport = new ArrayList<>();

        URLClassLoader loader =null;

        Map<String,Classe> attributs= new HashMap<>();
        // verification de la liste
        if (fichiersSource == null || fichiersSource.isEmpty()) {
            return classeImport;
        }

        for (File fichier : fichiersSource) {
            try {
                loader = new URLClassLoader(new URL[]{fichier.toURL()});
            } catch (MalformedURLException e) {
                System.err.println("erreur chemin fichier incorect");
                e.printStackTrace();
            }
            if (fichier == null || !fichier.getName().endsWith(".class")) {
                continue;
            }

            try {
                //chargement de la classe
                String nomClasse = fichier.getName().replace(".class", "");
                Class<?> classeJava = Class.forName(nomClasse, false, loader);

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


                // Construction Classe
                Classe nouvelleClasse = new Classe(nom, fichier.toString(), true,attributs, List.of());
                classeImport.add(nouvelleClasse);
            } catch (Exception e) {
                    System.err.println(
                            "Impossible de charger la classe : " + fichier);
                    e.printStackTrace();
                }
            }

        return classeImport;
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