package com.me.gadc.controleurs;

import com.me.gadc.modeles.Sujet;
import com.me.gadc.observateurs.Observateur;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public abstract class Controleur implements EventHandler<ActionEvent> {
    private Sujet modele;
    private Observateur vue;

    public Controleur(Sujet modele, Observateur vue) {
        this.modele = modele;
        this.vue = vue;
    }

    public abstract void handle(ActionEvent event);
}
