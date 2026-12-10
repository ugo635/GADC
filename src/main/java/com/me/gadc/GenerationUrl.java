package com.me.gadc;

import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.List;

public class GenerationUrl {

    public static List<URL> extraireJar(List<Path> fichiersSource) {
        List<URL> urls = new java.util.ArrayList<>();
        if(fichiersSource==null){
            return urls;
        }
        //pour chaque fichier dans la liste des fichier choisi
        for (Path fichier : fichiersSource) {
            if (fichier==null){
                continue;//passe au prochain directement
            }
            try {
                //si le fichier est un dossier
                if (fichier.toFile().isDirectory()||fichier.toString().endsWith(".jar")) {
                    //ajout de l'url du dossier dans la liste des urls
                    urls.add(fichier.toUri().toURL());
                }
            } catch (MalformedURLException e) {
                System.err.println("Erreur lors de l'importation du fichier : " + fichier);
            }
        }
        return urls;
    }

//class<?> permet de lire nimporte quel type
    //urlClassLoader charge des classe depuis leurs url
    public static Class<?> chargerClasse(Path fichierClass, URLClassLoader loaderUrl) throws Exception {
        String nomFichier=fichierClass.getFileName().toString();
        String nomClasse=nomFichier.substring(0, nomFichier.length() -".class".length());
        return Class.forName(nomClasse, false, loaderUrl);
    }

    public static List<URL> extraireClass(List<Path> fichiersSource) {
        List<URL> urls = new java.util.ArrayList<>();
        if (fichiersSource==null) {
            return urls;
        }
        //pour chaque fichier dans la liste des fichier choisi
        for (Path fichier : fichiersSource) {
            if (fichier==null) {
                continue;
            }
            try {
                //extraireDossier(fichier, urls);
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

//    private static void extraireDossier(Path fichier, List<URL> urls) throws MalformedURLException {
//        //si le fichier est un dossier
//        if (fichier.toFile().isDirectory()) {
//            //ajout de l'url du dossier dans la liste des urls
//            urls.add(fichier.toUri().toURL());
//        }
//    }

}
