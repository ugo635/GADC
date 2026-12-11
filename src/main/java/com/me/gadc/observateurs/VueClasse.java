package com.me.gadc.observateurs;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.modeles.Sujet;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;

import javax.swing.*;
import java.util.List;

public class VueClasse extends VBox implements Observateur {
    private Classe classe;

    public VueClasse(Classe classe, ListeClasse listeClasse) {
        this.classe = classe;

        listeClasse.enregistrer(this);
        this.afficher();
    }

    @Override
    public void actualiser(Sujet sujet) {
        this.afficher();
    }

    private void afficher() {
        this.getChildren().clear();
        this.setStyle("-fx-background-color: #E0E0E0; -fx-border-color: black; -fx-border-width: 1px; -fx-border-style: solid; -fx-border-radius: 3px");

        this.setPrefSize(USE_COMPUTED_SIZE, USE_COMPUTED_SIZE);
        this.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        this.setPadding(new Insets(5, 5, 5, 5));

        // On affiche le nom de la classe
        Label nomClasse = new Label(this.classe.getNom());
        nomClasse.setMaxWidth(Double.MAX_VALUE);
        nomClasse.setAlignment(Pos.CENTER);
        this.getChildren().add(nomClasse);


        // On affiche les attributs
        List<String> attributs = this.classe.getStringAttribut();

        // Separateurs
        if (!attributs.isEmpty()) this.addSeperator();

        for (String nom : attributs) {
            Label label = new Label(nom);
            this.getChildren().add(label);
        }

        // On affiche les methodes
        List<String> methodes = this.classe.getStringMethodes();

        // Separateurs
        if (!methodes.isEmpty()) this.addSeperator();

        for (String nom : methodes) {
            Label label = new Label(nom);
            this.getChildren().add(label);
        }
    }

    private void addSeperator() {
        Separator separateur = new Separator();
        separateur.setPadding(new Insets(3, 0, 3, 0));
        this.getChildren().add(separateur);
    }
}
