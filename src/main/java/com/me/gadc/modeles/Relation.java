package com.me.gadc.modeles;

public class Relation {
    private String type;
    private Classe classeVisee;
    private Classe classeVisant;

    public Relation(String type, Classe classeVisee, Classe classeVisant) {
        this.type = type;
        this.classeVisee = classeVisee;
        this.classeVisant = classeVisant;
    }

    //getter et setter
    public String getType() {
        return type;
    }


}
