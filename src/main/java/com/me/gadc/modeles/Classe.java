package com.me.gadc.modeles;

import java.util.*;

public class Classe {
    private String nom;
    private String fichiersource;
    private boolean visible;
    private Map<String, Classe> attributs;
    private List<Methode> methodes;
    private final Map<TypeRelation, Set<String>> relations = new HashMap<>();

    public Classe(String nom, String fichiersource, boolean visible, Map<String, Classe> attributs, List<Methode> methodes) {
        this.nom = nom;
        this.fichiersource = fichiersource;
        this.visible = visible;
        if (methodes != null) this.methodes = methodes;
        else this.methodes = null;

        this.attributs = attributs == null ? new HashMap<>() : new HashMap<>(attributs);
        for (Classe type : this.attributs.values()) {
            ajouterAssociation(type.getNom());
        }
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

    public void ajouterAssociation(String nomClasse) {
        ajouterRelation(TypeRelation.ASSOCIATION, nomClasse.replace("[]", ""));
    }

    public Set<String> getAssociations() {
        return getRelations(TypeRelation.ASSOCIATION);
    }

    public void ajouterRelation(TypeRelation type, String cible) {
        if (!relations.containsKey(type)) {
            relations.put(type, new HashSet<>());
        }

        relations.get(type).add(cible);
    }

    public Set<String> getRelations(TypeRelation type) {
        return Collections.unmodifiableSet(relations.getOrDefault(type, Set.of()));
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
