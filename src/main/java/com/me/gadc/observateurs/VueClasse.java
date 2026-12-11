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

    public VueClasse(ListeClasse listeClasse) {

        listeClasse.enregistrer(this);
        this.afficher(listeClasse);
    }

    @Override
    public void actualiser(Sujet sujet) {
        this.afficher((ListeClasse) sujet);
    }

    private void afficher(ListeClasse listeClasse) {
        this.getChildren().clear();
        this.setStyle("-fx-background-color: #E0E0E0; -fx-border-color: black; -fx-border-width: 1px; -fx-border-style: solid; -fx-border-radius: 3px");

        this.setPrefSize(USE_COMPUTED_SIZE, USE_COMPUTED_SIZE);
        this.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        this.setPadding(new Insets(5, 5, 5, 5));

        // On affiche le nom de la classe
        Label nomClasse = new Label(listeClasse.getFirst().getNom());
        nomClasse.setMaxWidth(Double.MAX_VALUE);
        nomClasse.setAlignment(Pos.CENTER);
        this.getChildren().add(nomClasse);


        // On affiche les attributs
        List<String> attributs = listeClasse.getFirst().getStringAttribut();

        // Separateurs
        if (!attributs.isEmpty()) this.addSeperator();

        for (String nom : attributs) {
            Label label = new Label(nom);
            this.getChildren().add(label);
        }

        // On affiche les methodes
        List<String> methodes = listeClasse.getFirst().getStringMethodes();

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
