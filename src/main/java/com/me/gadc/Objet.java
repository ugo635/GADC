package com.me.gadc;

public class Objet {
    private String nom;
    private String type;
    private boolean visible;

    public Objet(String nom, String type, boolean visible) {
        this.nom = nom;
        this.type = type;
        this.visible = visible;
    }

    //getters et setters
    public String getNom() {
        return nom;
    }
    public String getType() {
        return type;
    }
    public boolean isVisible() {
        return visible;
    }
}
