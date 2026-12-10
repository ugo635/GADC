package com.me.gadc;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class GenerationUrl {

    public static List<URL> extraireJar(List<Path> fichiersSource) {
        List<URL> urls = new java.util.ArrayList<>();
        //pour chaque fichier dans la liste des fichier choisi
        for (Path fichier : fichiersSource) {
            try {
                //si le fichier est un dossier
                if (fichier.toFile().isDirectory()) {
                    //ajout de l'url du dossier dans la liste des urls
                    urls.add(fichier.toUri().toURL());
                }
                //si le fichier est un jar
                if (fichier.toString().endsWith(".jar")) {
                    //ajout de l'url du jar dans la liste des urls
                    urls.add(fichier.toUri().toURL());
                }
            } catch (MalformedURLException e) {
                System.err.println("Erreur lors de l'importation du fichier : " + fichier);
            }
        }
        return urls;
    }

    public static List<URL> extraireClass(List<Path> fichiersSource) {
        List<URL> urls = new java.util.ArrayList<>();
        //pour chaque fichier dans la liste des fichier choisi
        for (Path fichier : fichiersSource) {
            try {
                extraireDossier(fichier, urls);
                //si le fichier est un .class
                if (fichier.toString().endsWith(".class")) {
                    Path racine = fichier.getParent();
                    if (racine != null) {
                        //ajout de l'url du .class dans la liste des urls
                        urls.add(racine.toUri().toURL());
                    }
                }

            } catch (MalformedURLException e) {
                System.err.println("Erreur lors de l'importation du fichier : " + fichier);
            }
        }
        return urls;
    }

    private static void extraireDossier(Path fichier, List<URL> urls) throws MalformedURLException {
        //si le fichier est un dossier
        if (fichier.toFile().isDirectory()) {
            //ajout de l'url du dossier dans la liste des urls
            urls.add(fichier.toUri().toURL());
        }
    }

}
