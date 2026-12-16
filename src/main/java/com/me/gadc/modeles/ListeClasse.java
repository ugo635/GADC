package com.me.gadc.modeles;

import com.me.gadc.observateurs.Observateur;

import java.util.ArrayList;
import java.util.List;

public class ListeClasse extends ArrayList<Classe> implements Sujet {

    private List<Observateur> obs;
    public ListeClasse() {
        this.obs = new ArrayList<>();
    }

    public void ajouterClasse(Classe classe) {
        if (classe == null) {
            return;
        }

        if (trouverClasseParNom(classe.getNom()) == null) {
            this.add(classe);
        }

        this.notifier();
    }

    public void supprimerClasse(Classe classe) {
        this.remove(classe);
        this.notifier();
    }

    public List<Classe> getClasses() {
        return new ArrayList<>(this);
    }

    public Classe trouverClasseParNom(String nom) {
        for (Classe classe : this) {
            if (classe.getNom().equals(nom)) {
                return classe;
            }
        }

        return null;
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
}