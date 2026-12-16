package com.me.gadc.controleurs;

import com.me.gadc.modeles.Sujet;
import com.me.gadc.observateurs.Observateur;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public abstract class Controleur implements EventHandler<ActionEvent> {
    private Sujet modele;

    public Controleur(Sujet modele) {
        this.modele = modele;
    }

    public abstract void handle(ActionEvent event);
}
