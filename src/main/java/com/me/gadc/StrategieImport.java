package com.me.gadc;

import java.io.File;
import java.util.List;

public interface StrategieImport {

    //methode interface importFichier
    public List<Classe> importation(List<File> Fichiers);

}
