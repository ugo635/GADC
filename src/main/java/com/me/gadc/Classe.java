package com.me.gadc;

import java.util.List;
import java.util.Map;

public class Classe {
    private String nom;
    private String fichierSource;
    private boolean visible;
    private Map<String, Classe> attributs;
    private List<Methode> methodes;

    public Classe(String nom, String fichiersource, boolean visible, Map<String, Classe> attributs, List<Methode> methodes) {
        this.nom = nom;
        this.fichierSource = fichiersource;
        this.visible = visible;
        if (attributs != null) this.attributs = attributs;
        else this.attributs = null;
        if (methodes != null) this.methodes = methodes;
        else this.methodes = null;
    }

    //getters et setters

    public String getNom() {
        return nom;
    }

    public String getFichiersource() {
        return fichierSource;
    }

    public boolean isVisible() {
        return visible;
    }

    public Map<String, Classe> getAttributs() {
        return attributs;
    }

    public List<Methode> getMethodes() {
        return methodes;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setAttributs(Map<String, Classe> attributs) {
        this.attributs = attributs;
    }

    public void setMethodes(List<Methode> methodes) {
        this.methodes = methodes;
    }

}
