package com.me.gadc;

public class Methode {
    private String nom;
    private boolean type;
    private boolean constructeur;

    public Methode(String nom, boolean type, boolean constructeur) {
        this.nom = nom;
        this.type = type;
        this.constructeur = constructeur;
    }

    //getters et setters
    public String getNom() {
        return nom;
    }
    public boolean isType() {
        return type;
    }
    public boolean isConstructeur() {
        return constructeur;
    }
}
