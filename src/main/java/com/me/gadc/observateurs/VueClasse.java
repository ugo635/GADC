package com.me.gadc.observateurs;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import com.me.gadc.modeles.Sujet;
import com.me.gadc.modeles.TypeRelation;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Polyline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class VueClasse extends FlowPane implements Observateur {
    private final List<Fleche> fleches = new ArrayList<>();

    public VueClasse(ListeClasse listeClasse) {
        super(24, 30);
        setPadding(new Insets(30, 16, 8, 16));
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
        Map<String, List<Fleche>> flechesEntrantes = new HashMap<>();

        for (Classe classe : listeClasse) {
            VBox rendu = creerBoite(classe);
            getChildren().add(rendu);
            boites.put(classe.getNom(), rendu);
            flechesEntrantes.put(classe.getNom(), new ArrayList<>());
        }

        // Regrouper les flèches qui visent la même classe.
        for (Classe classe : listeClasse) {
            VBox depart = boites.get(classe.getNom());
            for (TypeRelation type : TypeRelation.values()) {
                for (String nom : classe.getRelations(type)) {
                    VBox arrivee = boites.get(nom);
                    if (arrivee != null && arrivee != depart) {
                        flechesEntrantes.get(nom).add(new Fleche(depart, arrivee, type));
                    }
                }
            }
        }

        // Répartir les pointes sur le bord de chaque boîte.
        for (Classe classe : listeClasse) {
            List<Fleche> entrees = flechesEntrantes.get(classe.getNom());
            for (int i = 0; i < entrees.size(); i++) {
                Fleche fleche = entrees.get(i);
                fleche.position = (i + 1.0) / (entrees.size() + 1);
                fleches.add(fleche);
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
        // Répartir les traits horizontaux dans l'espace au-dessus de chaque rangée.
        Map<Double, List<Fleche>> parRangee = new TreeMap<>();
        for (Node boite : getManagedChildren()) {
            double haut = boite.getLayoutY();
            if (!parRangee.containsKey(haut)) {
                parRangee.put(haut, new ArrayList<>());
            }
        }
        for (Fleche fleche : fleches) {
            double haut = Math.max(fleche.depart.getLayoutY(), fleche.arrivee.getLayoutY());
            parRangee.get(haut).add(fleche);
        }
        double hautPrecedent = 0;
        for (double haut : parRangee.keySet()) {
            List<Fleche> rangee = parRangee.get(haut);
            double espacement = (getVgap() - 10) / (rangee.size() + 1);
            for (int i = 0; i < rangee.size(); i++) {
                double coude = haut - getVgap() + (i + 1) * espacement;
                rangee.get(i).positionner(coude, hautPrecedent);
            }
            hautPrecedent = haut;
        }
    }

    private static class Fleche extends Group {
        private final VBox depart;
        private final VBox arrivee;
        private final Polyline trait = new Polyline();
        private final Polygon triangle = new Polygon();
        private final TypeRelation type;
        private double position;

        public Fleche(VBox depart, VBox arrivee, TypeRelation type) {
            this.depart = depart;
            this.arrivee = arrivee;
            this.type = type;
            setManaged(false);
            setMouseTransparent(true);
            trait.setStrokeWidth(1.5);
            getChildren().add(trait);

            if (type == TypeRelation.IMPLEMENTATION) {
                trait.getStrokeDashArray().addAll(7.0, 5.0);
            }
            if (type != TypeRelation.ASSOCIATION) {
                triangle.setFill(Color.WHITE);
                triangle.setStroke(Color.BLACK);
                triangle.setStrokeWidth(1.5);
                getChildren().add(triangle);
            }
        }

        public void positionner(double coude, double hautPrecedent) {
            Bounds source = depart.getBoundsInParent();
            Bounds cible = arrivee.getBoundsInParent();
            // Décaler les départs quand une classe a plusieurs types de liens.
            double x1 = source.getMaxX() - 12;
            if (type == TypeRelation.HERITAGE) {
                x1 = source.getMinX() + 12;
            } else if (type == TypeRelation.IMPLEMENTATION) {
                x1 = source.getMinX() + source.getWidth() / 3;
            }
            double y1 = source.getMinY();
            double x2 = cible.getMaxX() - cible.getWidth() * position;
            double y2 = cible.getMinY();
            int sens = 1;

            if (Math.min(y1, y2) < hautPrecedent) {
                // Contourner les rangées intermédiaires par la marge gauche.
                double marge = 3 + 10 * position;
                double ecart = Math.max(y1, y2) - coude;
                trait.getPoints().setAll(x1, y1, x1, y1 - ecart, marge, y1 - ecart,
                        marge, y2 - ecart, x2, y2 - ecart);
            } else {
                if (y1 < y2) {
                    y1 = source.getMaxY();
                } else if (y1 > y2) {
                    y2 = cible.getMaxY();
                    sens = -1;
                }
                trait.getPoints().setAll(x1, y1, x1, coude, x2, coude);
            }

            if (type == TypeRelation.ASSOCIATION) {
                double base = y2 - sens * 7;
                trait.getPoints().addAll(x2, y2, x2 - 4, base, x2, y2, x2 + 4, base);
            } else {
                double base = y2 - sens * 10;
                trait.getPoints().addAll(x2, base);
                triangle.getPoints().setAll(x2 - 6, base, x2, y2, x2 + 6, base);
            }
        }
    }

}
