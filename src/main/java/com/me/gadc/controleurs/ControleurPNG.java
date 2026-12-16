package com.me.gadc.controleurs;
import com.me.gadc.modeles.Sujet;
import com.me.gadc.observateurs.Observateur;
import javafx.event.ActionEvent;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ControleurPNG extends Controleur{
    private final BorderPane borderPane;
    private final File destination;

    public ControleurPNG(Sujet modele, BorderPane bp, File dest) {
        super(modele);
        this.borderPane = bp;
        this.destination = dest;
    }

    @Override
    public void handle(ActionEvent event) {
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
