package com.me.gadc;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.modeles.Methode;
import com.me.gadc.observateurs.VueClasse;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;
import java.util.Map;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        ImportFichiersClass ifc = new ImportFichiersClass();
        File file = new File("src/main/resources/test_import_class/station_meteo/DonneesMeteo.class");
        List<Classe> lc = ifc.importation(List.of(file));

        ListeClasse listeClasse = new ListeClasse();
        lc.forEach(listeClasse::ajouterClasse);

        VueClasse vc = new VueClasse(listeClasse);
        root.setCenter(vc);

        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Generation automatique de diagramme de classes");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}