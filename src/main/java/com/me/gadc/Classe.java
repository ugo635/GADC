package com.me.gadc;

import java.util.List;
import java.util.Map;

public class Classe {
    private String nom;
    private String fichiersource;
    private boolean visible;
    private Map<String, Relation> attributs;
    private List<Methode> methodes;
    private List<Relation> relations;

    public Classe(String nom, String fichiersource, boolean visible, Map<String, Relation> attributs, List<Methode> methodes, List<Relation> relations) {
        this.nom = nom;
        this.fichiersource = fichiersource;
        this.visible = visible;
        if (attributs != null) this.attributs = attributs;
        else this.attributs = null;
        if (methodes != null) this.methodes = methodes;
        else this.methodes = null;
        if (relations != null) this.relations = relations;
        else this.relations = null;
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

    public Map<String, Relation> getAttributs() {
        return attributs;
    }

    public List<Methode> getMethodes() {
        return methodes;
    }

    public List<Relation> getRelations() {
        return relations;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setAttributs(Map<String, Relation> attributs) {
        this.attributs = attributs;
    }

    public void setMethodes(List<Methode> methodes) {
        this.methodes = methodes;
    }

    public void setRelations(List<Relation> relations) {
        this.relations = relations;
    }

}
