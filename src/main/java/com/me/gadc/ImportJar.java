package com.me.gadc;

import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ImportJar implements StrategieImport {

    public List<Classe> importation(List<Path> fichiersSource) {
        List<Classe> classes = new ArrayList<>();
        //si la liste des fichiers source est vide
        if (fichiersSource == null || fichiersSource.isEmpty()) {
            return classes;
        }

        List<URL> urls = GenerationUrl.extraireJar(fichiersSource);
        return classes;
    }


}
