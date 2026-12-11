package com.me.gadc;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args){
        File file = new File("C:/Users/kpapo/MAIN/BUT_S3/CODE_S3/QDEV/TP4/src/cafe/Boisson.class");
        System.out.println(file.exists());

        ImportFichiersClass ifc = new ImportFichiersClass();
        List<Classe> classes = ifc.importation(List.of(file));

        for (Classe c : classes) {
            System.out.println(c);
        }
    }
}
