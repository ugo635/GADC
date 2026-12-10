package com.me.gadc;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ImportFichiersClass implements StrategieImport {

   @Override
    public  List<Classe> importation(List<Path> fichiersSource){
       //verif
       List<Classe> classeImport = new ArrayList<>();
       List<URL> urls = GenerationUrl.extraireClass(fichiersSource);
       if (urls.isEmpty()) {return classeImport;}
       URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]));

       for(Path fichier:fichiersSource){
           if(fichier==null||!fichier.toString().endsWith(".class")){
               continue;
           }


       }
   }

    private String modificateurs(int acces) {
        StringBuilder sb = new StringBuilder();
        if (Modifier.isPublic(acces)){
            sb.append("public ");
        }
        if (Modifier.isPrivate(acces)){
            sb.append("private ");
        }
        if (Modifier.isProtected(acces)){
            sb.append("protected ");
        }
        if (Modifier.isStatic(acces)){
            sb.append("static ");
        }
        if (Modifier.isFinal(acces)){
            sb.append("final ");
        }
        if (Modifier.isAbstract(acces)){
            sb.append("abstract ");
        }
        return sb.toString().trim();
    }

}