package com.me.gadc.observateurs;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.modeles.Sujet;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.util.List;

public class VueClasse extends FlowPane implements Observateur {

    public VueClasse(ListeClasse listeClasse) {
        super(16, 16);
        setPadding(new Insets(16));
        setRowValignment(VPos.TOP);

        listeClasse.enregistrer(this);
        this.afficher(listeClasse);
    }

    @Override
    public void actualiser(Sujet sujet) {
        this.afficher((ListeClasse) sujet);
    }

    private void afficher(ListeClasse listeClasse) {
        this.getChildren().clear();

        for (Classe classe : listeClasse) {
            VBox rendu = new VBox();

            rendu.setStyle("-fx-background-color: #E0E0E0; -fx-border-color: black; -fx-border-width: 1px; -fx-border-style: solid; -fx-border-radius: 3px");

            rendu.setPrefSize(USE_COMPUTED_SIZE, USE_COMPUTED_SIZE);
            rendu.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
            rendu.setPadding(new Insets(5, 5, 5, 5));

            // On affiche le nom de la classe
            Label nomClasse = new Label(classe.getNom());
            nomClasse.setMaxWidth(Double.MAX_VALUE);
            nomClasse.setAlignment(Pos.CENTER);
            rendu.getChildren().add(nomClasse);

            // On affiche les attributs
            List<String> attributs = classe.getStringAttribut();

            // Separateurs
            if (!attributs.isEmpty()) this.addSeperator(rendu);

            for (String nom : attributs) {
                Label label = new Label(nom);
                rendu.getChildren().add(label);
            }

            // On affiche les methodes
            List<String> methodes = classe.getStringMethodes();

            // Separateurs
            if (!methodes.isEmpty()) this.addSeperator(rendu);

            for (String nom : methodes) {
                Label label = new Label(nom);
                rendu.getChildren().add(label);
            }

            this.getChildren().add(rendu);
        }
    }

    private void addSeperator(VBox rendu) {
        Separator separateur = new Separator();
        separateur.setPadding(new Insets(3, 0, 3, 0));
        rendu.getChildren().add(separateur);
    }
}
