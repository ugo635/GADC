package com.me.gadc;

public class Import {

    public static Classe importFichier(String FichierSource) {
        Class classe = null;
        try{
            classe=Class.forName(FichierSource);
        }catch(ClassNotFoundException e){
            System.out.println("Classe introuvable");
        }

        return null;
    }
}
