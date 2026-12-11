package com.me.gadc;

import com.me.gadc.modeles.Classe;

import java.io.File;
import java.util.List;

public interface StrategieImport {

    //methode interface importFichier
    List<Classe> importation(List<File> Fichiers);

}
