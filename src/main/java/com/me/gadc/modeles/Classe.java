package com.me.gadc.modeles;

import com.me.gadc.observateurs.Observateur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Classe implements Sujet {
    private String nom;
    private String fichiersource;
    private boolean visible;
    private Map<String, Classe> attributs;
    private List<Methode> methodes;
    private List<Relation> relations;
    private List<Observateur> obs;

    public Classe(String nom, String fichiersource, boolean visible, Map<String, Relation> attributs, List<Methode> methodes, List<Relation> relations) {
        this.nom = nom;
        this.fichiersource = fichiersource;
        this.visible = visible;
        if (methodes != null) this.methodes = methodes;
        else this.methodes = null;
        if (relations != null) this.relations = relations;
        else this.relations = null;
        this.attributs = new HashMap<>();
        this.obs = new ArrayList<>();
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

    @Override
    public void enregistrer(Observateur obs) {
        this.obs.add(obs);
    }

    @Override
    public void supprimer(Observateur obs) {
        this.obs.remove(obs);
    }

    @Override
    public void notifier() {
        for (Observateur obs : this.obs) {
            obs.actualiser(this);
        }
    }

    public List<String> getStringMethodes() {
        List<String> methodes = new ArrayList<>();
        String s = "";
        for (Methode m : this.methodes) {
            s += m.getNom();
            if (m.parametresvide()) {
                s += "():";
            } else {
                s += "(";
                for (Classe c : m.getParametres()) {
                    s += c.getNom() + ": " + "to be continued , ";
                }
                s += ")";
            }
            methodes.add(s);
            s = "";
        }
        return methodes;
    }

    public List<String> getStringAtribut(){
        List<String> attributs = new ArrayList<>();
        String s = "";
        for(String st : this.attributs.keySet()) {
            Classe r = this.attributs.get(s);
            s += r.getNom();
            attributs.add(s);
            s = "";
        }
        return attributs;
    }
}
