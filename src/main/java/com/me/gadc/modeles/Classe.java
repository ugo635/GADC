package com.me.gadc.modeles;

import com.me.gadc.observateurs.Observateur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Classe  {
    private String nom;
    private String fichiersource;
    private boolean visible;
    private Map<String, Classe> attributs;
    private List<Methode> methodes;
    private List<Relation> relations;


    public Classe(String nom, String fichiersource, boolean visible, Map<String, Classe> attributs, List<Methode> methodes, List<Relation> relations) {
        this.nom = nom;
        this.fichiersource = fichiersource;
        this.visible = visible;
        if (methodes != null) this.methodes = methodes;
        else this.methodes = null;
        if (relations != null) this.relations = relations;
        else this.relations = null;

        this.attributs = attributs == null ? new HashMap<>() : new HashMap<>(attributs);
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
