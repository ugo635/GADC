package com.me.gadc;

public class Classe {
    private String nom;
    private String fichiersource;
    private boolean visible;

    public Classe(String nom, String fichiersource, boolean visible) {
        this.nom = nom;
        this.fichiersource = fichiersource;
        this.visible = visible;
    }

    //getters et setters

    public String getNom() {
        return nom;
    }

    public String getFichiersource() {
        return fichiersource;
    }

    public boolean isVisible() {
        return visible;
    }

}
