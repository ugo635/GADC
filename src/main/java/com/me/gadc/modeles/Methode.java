package com.me.gadc.modeles;

import java.util.List;

public class Methode {
    private String nom;
    private boolean type;
    private boolean constructeur;
    private List<Classe> parametres;
    private Classe retourne;

    public Methode(String nom, boolean type, boolean constructeur, List<Classe> parametres, Classe retourne) {
        this.nom = nom;
        this.type = type;
        this.constructeur = constructeur;
        this.parametres = parametres;
        if (retourne != null) this.retourne = retourne;
    }

    //getters et setters
    public String getNom() {
        return nom;
    }

    public boolean parametresvide() {
        if (parametres.isEmpty()) return true;
        else return false;
    }

    public List<Classe> getParametres() {
        return this.parametres;
    }


    public boolean isConstructeur() {
        return constructeur;
    }


}

