package com.me.gadc.observateurs;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.modeles.Sujet;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Polyline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VueClasse extends FlowPane implements Observateur {

    private final List<Fleche> fleches = new ArrayList<>();

    public VueClasse(ListeClasse listeClasse) {
        super(24, 28);
        setPadding(new Insets(28, 16, 12, 16));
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
        fleches.clear();
        Map<String, VBox> boites = new HashMap<>();
        Map<String, List<VBox>> origines = new HashMap<>();

        for (Classe classe : listeClasse) {
            VBox rendu = creerBoite(classe);
            getChildren().add(rendu);
            boites.put(classe.getNom(), rendu);
            origines.put(classe.getNom(), new ArrayList<>());
        }

        // Pour chaque classe, retrouver les boîtes qui pointent vers elle.
        for (Classe classe : listeClasse) {
            VBox depart = boites.get(classe.getNom());
            for (String nom : classe.getAssociations()) {
                if (boites.containsKey(nom) && !nom.equals(classe.getNom())) {
                    origines.get(nom).add(depart);
                }
            }
        }

        // Répartir les pointes sur le bord de chaque boîte.
        for (Classe classe : listeClasse) {
            VBox arrivee = boites.get(classe.getNom());
            List<VBox> departs = origines.get(classe.getNom());
            for (int i = 0; i < departs.size(); i++) {
                double position = (i + 1.0) / (departs.size() + 1);
                fleches.add(new Fleche(departs.get(i), arrivee, position));
            }
        }
        getChildren().addAll(0, fleches);
    }

    private VBox creerBoite(Classe classe) {
        VBox rendu = new VBox();
        rendu.setStyle("-fx-background-color: #E0E0E0; -fx-border-color: black; -fx-border-width: 1px; -fx-border-style: solid; -fx-border-radius: 3px");
        rendu.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        rendu.setPadding(new Insets(5));

        Label nomClasse = new Label(classe.getNom());
        nomClasse.setMaxWidth(Double.MAX_VALUE);
        nomClasse.setAlignment(Pos.CENTER);
        rendu.getChildren().add(nomClasse);

        ajouterSection(rendu, classe.getStringAttribut());
        ajouterSection(rendu, classe.getStringMethodes());
        return rendu;
    }

    private void ajouterSection(VBox rendu, List<String> lignes) {
        if (lignes.isEmpty()) {
            return;
        }
        Separator separateur = new Separator();
        separateur.setPadding(new Insets(3, 0, 3, 0));
        rendu.getChildren().add(separateur);
        for (String ligne : lignes) {
            rendu.getChildren().add(new Label(ligne));
        }
    }

    @Override
    protected void layoutChildren() {
        super.layoutChildren();
        for (Fleche fleche : fleches) {
            fleche.positionner();
        }
    }

    private static class Fleche extends Polyline {
        private final VBox depart;
        private final VBox arrivee;
        private final double position;

        public Fleche(VBox depart, VBox arrivee, double position) {
            this.depart = depart;
            this.arrivee = arrivee;
            this.position = position;
            setManaged(false);
            setMouseTransparent(true);
            setStrokeWidth(1.5);
        }

        public void positionner() {
            Bounds source = depart.getBoundsInParent();
            Bounds cible = arrivee.getBoundsInParent();
            double x1 = source.getMinX() + source.getWidth() * position;
            double y1 = source.getMinY();
            double x2 = cible.getMaxX() - cible.getWidth() * position;
            double y2 = cible.getMinY();
            double pointe = 7;

            if (y1 < y2) {
                y1 = source.getMaxY();
            } else if (y1 > y2) {
                y2 = cible.getMaxY();
                pointe = -7;
            } else if (source.getCenterX() < cible.getCenterX()) {
                x1 = source.getMaxX() - 12;
            } else {
                x1 = source.getMinX() + 12;
            }

            // Le segment horizontal passe dans l'espace libre au-dessus de la rangée.
            double hautRangee = Math.max(source.getMinY(), cible.getMinY());
            double coude = hautRangee - 26 + 18 * position;

            getPoints().setAll(x1, y1, x1, coude, x2, coude, x2, y2,
                    x2 - 4, y2 - pointe, x2, y2, x2 + 4, y2 - pointe);
        }
    }

}
