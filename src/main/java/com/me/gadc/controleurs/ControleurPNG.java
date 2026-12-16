package com.me.gadc.controleurs;
import com.me.gadc.modeles.Sujet;
import com.me.gadc.observateurs.Observateur;
import javafx.event.ActionEvent;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ControleurPNG extends Controleur{
    private final BorderPane borderPane;

    public ControleurPNG(Sujet modele, BorderPane bp) {
        super(modele);
        this.borderPane = bp;
    }

    @Override
    public void handle(ActionEvent event) {
        //demande ou enregistrer le fichier
        FileChooser fileChooser = new FileChooser();
        fileChooser.setInitialFileName("diagramme.png");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image PNG", "*.png"));

        File destination = fileChooser.showSaveDialog(borderPane.getScene().getWindow());

        //cas annulation
        if (destination == null) return;

        //si pas de .png a la fin l'ajoute auto
        if (!destination.getName().toLowerCase().endsWith(".png")) {
            destination = new File(destination.getParentFile(), destination.getName() + ".png");
        }

        PngExport.PNG(borderPane, destination);
    }

    private static class PngExport {
        public static void PNG(BorderPane borderPane, File dest) {
            WritableImage img = borderPane.snapshot(new SnapshotParameters(), null);
            int w = (int) img.getWidth();
            int h = (int) img.getHeight();

            BufferedImage bi = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            PixelReader pr = img.getPixelReader();
            if (pr != null) {
                for (int y = 0; y < h; y++) {
                    for (int x = 0; x < w; x++) {
                        bi.setRGB(x, y, pr.getArgb(x, y));
                    }
                }
            }
            try {
                ImageIO.write(bi, "PNG", dest);
                System.out.println("image exportée " + dest.getAbsolutePath());
            } catch (IOException e) {
                System.err.println("Erreur lors de l'exportation : " + e.getMessage());
            }

        }
    }
}
