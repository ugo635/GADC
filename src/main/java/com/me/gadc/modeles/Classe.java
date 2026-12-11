package com.me.gadc.modeles;

import com.me.gadc.observateurs.Observateur;

import java.util.*;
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

        for (Methode methode : this.methodes) {
            StringBuilder signature = new StringBuilder(methode.getNom());
            signature.append("(");

            boolean premier = true;

            for (Classe parametre : methode.getParametres()) {
                if (!premier) signature.append(", ");

                signature.append(parametre.getNom());
                premier = false;
            }

            signature.append(")");

            if (!methode.isConstructeur()) {
                signature.append(": ");

                if (methode.getRetourne() == null) {
                    signature.append("void");
                } else {
                    signature.append(methode.getRetourne().getNom());
                }
            }

            methodes.add(signature.toString());
        }

        return methodes;
    }

    public List<String> getStringAttribut() {
        List<String> resultat = new ArrayList<>();
        List<String> noms = new ArrayList<>(this.attributs.keySet());

        for (String nom : noms) {
            Classe type = this.attributs.get(nom);
            resultat.add(nom + " : " + type.getNom());
        }

        return resultat;
    }
}
