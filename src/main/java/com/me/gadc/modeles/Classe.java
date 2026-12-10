package com.me.gadc.modeles;

import com.me.gadc.observateurs.Observateur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Classe implements Sujet {
    private String nom;
    private String fichiersource;
    private boolean visible;
    private Map<String, Classe> attributs;
    private List<Methode> methodes;
    private List<Relation> relations;
    private List<Observateur> obs;

    public Classe(String nom, String fichiersource, boolean visible, Map<String, Classe> attributs, List<Methode> methodes, List<Relation> relations) {
        this.nom = nom;
        this.fichiersource = fichiersource;
        this.visible = visible;
        if (methodes != null) this.methodes = methodes;
        else this.methodes = null;
        if (relations != null) this.relations = relations;
        else this.relations = null;

        this.attributs = attributs == null ? new HashMap<>() : new HashMap<>(attributs);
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
        for (Methode m : this.methodes) {
            String parametres = m.getParametres().stream()
                    .map(Classe::getNom)
                    .collect(Collectors.joining(", "));
            String signature = m.getNom() + "(" + parametres + ")";
            if (!m.isConstructeur()) {
                signature += " : " + (m.getRetourne() == null ? "void" : m.getRetourne().getNom());
            }
            methodes.add(signature);
        }
        return methodes;
    }

    public List<String> getStringAttribut() {
        return attributs.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entree -> entree.getKey() + " : " + entree.getValue().getNom())
                .collect(Collectors.toList());
    }
}
