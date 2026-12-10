package com.me.gadc;

import java.nio.file.Path;
import java.util.List;

public interface StrategieImport {

    //methode interface importFichier
    public List<Classe> importation(List<Path> Fichiers);

}
