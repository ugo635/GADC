package com.me.gadc;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args){
        File file = new File("SBO-0.8.1-beta.5+26.2-fabric.jar");
        System.out.println(file.getAbsolutePath());
        List<File> fileList = List.of(file);
        List<URL> u=GenerationClassPath.generePaths(fileList);
        for (URL url : u) {
        System.out.println(url.toString());}
    }

}
