package com.me.gadc.observateurs;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.Sujet;

public class VueClasse implements Observateur {
    private Classe classe;

    public VueClasse(Classe classe) {
        this.classe = classe;
    }

    @Override
    public void actualiser(Sujet sujet) {

    }
}
