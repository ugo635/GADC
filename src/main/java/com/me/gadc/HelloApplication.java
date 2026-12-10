package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.observateurs.VueClasse;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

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
