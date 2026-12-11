package com.me.gadc;

import com.me.gadc.modeles.Classe;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class ImportJar implements StrategieImport {

    /**
     * importation des classes de jar(plusieurs possible) dans une liste, renvoie une liste de Classe faite
     * @param fichiersSource
     * @return
     */
    public List<Classe> importation(List<File> fichiersSource) {
        List<Classe> classes = new ArrayList<>();
        if (fichiersSource.isEmpty() || fichiersSource==null) {return classes;}
        //liste des .class extrait dans le jar
        List<File> f=new ArrayList<>();
        ImportFichiersClass importClass =new ImportFichiersClass();
        for (File fichier : fichiersSource) {
            try {
                f=extractionClassJar(fichier);
            }catch (Exception e){
                System.err.println("erreur extraction.jar");
                e.printStackTrace();
            }
            classes.addAll(importClass.importation(f));
        }

        return classes;
    }


    /**
     * prend les .class d'un jar et les retourne dans une liste
     * @param fichier
     * @return
     * @throws Exception
     */
    private List<File> extractionClassJar(File fichier) throws Exception {
        List<File> classes = new ArrayList<>();
        JarFile jar = new JarFile(fichier);
        URLClassLoader loader = new URLClassLoader(new URL[]{fichier.toURL()});

        for (JarEntry entree : Collections.list(jar.entries())) {
            String nom = entree.getName();
            if (!nom.endsWith(".class") || nom.startsWith("META-INF/") || nom.equals("module-info.class")) {
                continue;
            }

            classes.add(new File(nom));
        }
        return classes;
    }

}
