package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.observateurs.VueClasse;
import com.me.gadc.modeles.Methode;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();


        Classe typeString = new Classe("String", "java/lang/String.java", true, new HashMap<>(), new ArrayList<>(), new ArrayList<>());


        List<Classe> paramsMethode = new ArrayList<>();
        paramsMethode.add(typeString);

        Methode methode = new Methode("methodeA", true, paramsMethode, null);
        List<Methode> listeMethodes = new ArrayList<>();
        listeMethodes.add(methode);


        Classe classe = new Classe("machin", "../machin", true, new HashMap<>(), listeMethodes, new ArrayList<>());

        Classe classe = new Classe("machin","../machin", true, null, null, null);
        VueClasse vc = new VueClasse(classe);

        root.setCenter(vc);

        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
