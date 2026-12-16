package com.me.gadc;

import com.me.gadc.controleurs.ControleurPNG;
import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.observateurs.VueClasse;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        Button btnExport = new Button("Exporter en PNG");
        // Avec un .class
        //ImportFichiersClass ifc = new ImportFichiersClass();
        //File file = new File("src/main/resources/test_import_class/station_meteo/DonneesMeteo.class");
        //List<Classe> lc = ifc.importation(List.of(file));

        // Avec un .jar
        ImportJar ij = new ImportJar();
        File file = new File("src/main/resources/test_import_jar/station_meteo.jar");
        List<Classe> lc = ij.importation(file);
        ListeClasse listeClasse = new ListeClasse();
        lc.forEach(listeClasse::ajouterClasse);

        ScrollPane diagramme = new ScrollPane(new VueClasse(listeClasse));
        diagramme.setFitToWidth(true);
        root.setCenter(diagramme);

        ControleurPNG controlExportPNG = new ControleurPNG(listeClasse, root);
        btnExport.setOnAction(controlExportPNG);
        root.setTop(btnExport);


        VueClasse vc = new VueClasse(listeClasse);
        root.setCenter(vc);

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Generation automatique de diagramme de classes");
        stage.setResizable(false); // A garder pour moi
        stage.setScene(scene);
        stage.show();
    }
}