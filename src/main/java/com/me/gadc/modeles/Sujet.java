package com.me.gadc.modeles;

import com.me.gadc.observateurs.Observateur;

public interface Sujet {
    void enregistrer(Observateur obs);
    void supprimer(Observateur obs);
    void notifier();
}
