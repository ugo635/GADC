package com.me.gadc;

import java.util.List;

public class Methode {
    private String nom;
    private boolean constructeur;
    private List<Classe> parametres;
    private Classe retourne;

    public Methode(String nom, boolean constructeur, List<Classe> parametres, Classe retourne) {
        this.nom = nom;
        this.constructeur = constructeur;
        this.parametres = parametres;
        if (retourne != null) this.retourne = retourne;
    }

    //getters et setters
    public String getNom() {
        return nom;
    }

    public boolean isConstructeur() {
        return constructeur;
    }

    public List<Classe> getParametres() {
        return parametres;
    }

    public Classe getRetourne() {
        return retourne;
    }

    public void setRetourne(Classe retourne) {
        this.retourne = retourne;
    }

    public void setConstructeur(boolean constructeur) {
        this.constructeur = constructeur;
    }

    public void setParametres(List<Classe> parametres) {
        this.parametres = parametres;
    }
}
