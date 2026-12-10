package com.me.gadc;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ImportJar implements StrategieImport {

    public List<Classe> importation(List<File> fichiersSource) {
        List<Classe> classes = new ArrayList<>();
        for (File fichier : fichiersSource) {
            fichier.getAbsolutePath();
        }

        return classes;
    }



}
