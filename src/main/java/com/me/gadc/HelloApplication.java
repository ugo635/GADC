package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.modeles.Methode;
import com.me.gadc.observateurs.VueClasse;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        Classe chaine = new Classe("String", null, true, Map.of(), List.of(), List.of());
        Classe entier = new Classe("int", null, true, Map.of(), List.of(), List.of());

        Classe personne = new Classe("Personne", "Personne.java", true,
                Map.of("nom", chaine, "age", entier),
                List.of(
                        new Methode("Personne", true, List.of(chaine, entier), null),
                        new Methode("getNom", false, List.of(), chaine),
                        new Methode("getAge", false, List.of(), entier),
                        new Methode("setAge", false, List.of(entier), null)
                ), List.of());

        ListeClasse listeClasse = new ListeClasse();
        listeClasse.ajouterClasse(personne);

        VueClasse vc = new VueClasse(personne, listeClasse);
        root.setCenter(vc);

        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Generation automatique de diagramme de classes");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}