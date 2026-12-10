package com.me.gadc.observateurs;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.Sujet;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.List;

public class VueClasse extends VBox implements Observateur {
    private Classe classe;

    public VueClasse(Classe classe) {
        this.classe = classe;

        classe.enregistrer(this);
        this.actualiser(classe);
    }

    @Override
    public void actualiser(Sujet sujet) {
        this.getChildren().clear();
        this.setStyle("-fx-border-color: black; -fx-border-width: 1px; -fx-border-style: solid; -fx-border-radius: 3px");

        this.setPrefSize(USE_COMPUTED_SIZE, USE_COMPUTED_SIZE);
        this.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        this.setPadding(new Insets(5, 5, 5, 5));

        List<String> attributs = /*this.classe.getStringAttributs()*/ List.of("- nom: String", "- constructor: boolean");
        List<String> methodes = /*this.classe.getStringMethodes()*/ List.of("+ getNom(): String", "+ isConstructor(): boolean");

        for (String nom : attributs) {
            Label label = new Label(nom);
            this.getChildren().add(label);
        }

        for (String nom : methodes) {
            Label label = new Label(nom);
            this.getChildren().add(label);
        }
    }
}
