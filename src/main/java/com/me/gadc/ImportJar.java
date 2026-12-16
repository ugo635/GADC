package com.me.gadc;

import com.me.gadc.modeles.Classe;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class ImportJar implements StrategieImport {

    @Override
    public List<Classe> importation(List<File> fichiersSource) {
        List<Classe> classes = new ArrayList<>();
        if (fichiersSource == null) return classes;

        for (File fichier : fichiersSource) {
            if (fichier == null) continue;
            try (JarFile jar = new JarFile(fichier);
                 URLClassLoader loader = new URLClassLoader(new URL[] { fichier.toURI().toURL() })) {
                for (String entree : nomsEntreesClasses(jar)) {
                    String nomClasse = entree.substring(0, entree.length() - ".class".length()).replace('/', '.');
                    try {
                        Class<?> classeJava = Class.forName(nomClasse, false, loader);
                        classes.add(ImportFichiersClass.convertirClasse(classeJava, fichier + "!/" + entree));
                    } catch (ClassNotFoundException | LinkageError e) {
                        System.err.println("Impossible de charger " + nomClasse + " depuis " + fichier + " : " + e);
                    }
                }
            } catch (IOException e) {
                System.err.println("Impossible de lire le JAR " + fichier + " : " + e);
            }
        }
        return classes;
    }

    public List<Classe> importation(File fichierSource) {
        return importation(Collections.singletonList(fichierSource));
    }

    /** Liste les chemins des classes à l'intérieur de l'archive. */
    public List<File> extractionClassJar(File fichier) throws IOException {
        try (JarFile jar = new JarFile(fichier)) {
            List<File> entrees = new ArrayList<>();
            for (String nom : nomsEntreesClasses(jar)) {
                entrees.add(new File(nom));
            }
            return entrees;
        }
    }

    private List<String> nomsEntreesClasses(JarFile jar) {
        List<String> noms = new ArrayList<>();
        for (JarEntry entree : Collections.list(jar.entries())) {
            String nom = entree.getName();
            if (nom.endsWith(".class") && !nom.startsWith("META-INF/") && !nom.equals("module-info.class")) {
                noms.add(nom);
            }
        }
        return noms;
    }
}
