package com.me.gadc;

import java.io.File;
import java.util.List;

public class TestImportJar {
    public static void main(String[] args){
        File file = new File("src/main/java/com/me/gadc/SBO-0.8.1-beta.5+26.2-fabric.jar");
        System.out.println(file.getAbsolutePath());
        List<File> fileList = List.of(file);
        ImportJar i = new ImportJar();
        List<Classe> u= i.importation(fileList);
    }

}
