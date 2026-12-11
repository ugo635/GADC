package test;

import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.Methode;
import com.me.gadc.modeles.Relation;
import com.me.gadc.observateurs.Observateur;
import com.me.gadc.modeles.Sujet;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ClasseTest {

    @Test
    public void testConstructeurEtGetters() {
        Classe classe = new Classe(
                "Personne",
                "Personne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        assertEquals("Personne", classe.getNom());
        assertEquals("Personne.java", classe.getFichiersource());
        assertTrue(classe.isVisible());
    }


    @Test
    public void testGetStringMethodesAvecRetour() {
        Classe string = new Classe("String", "String.java", true, null, new ArrayList<>(), new ArrayList<>());
        Classe personne = new Classe("Personne", "Personne.java", true, null, new ArrayList<>(), new ArrayList<>());

        Methode methode = new Methode("getNom", false, new ArrayList<>(), string);

        List<Methode> methodes = new ArrayList<>();
        methodes.add(methode);

        Classe classe = new Classe(
                "Personne",
                "Personne.java",
                true,
                null,
                methodes,
                new ArrayList<>()
        );

        List<String> resultat = classe.getStringMethodes();

        assertEquals(1, resultat.size());
        assertEquals("getNom() : String", resultat.get(0));
    }

    @Test
    public void testGetStringMethodesAvecParametresEtVoid() {
        Classe string = new Classe("String", "String.java", true, null, new ArrayList<>(), new ArrayList<>());
        Classe integer = new Classe("Integer", "Integer.java", true, null, new ArrayList<>(), new ArrayList<>());

        List<Classe> parametres = new ArrayList<>();
        parametres.add(string);
        parametres.add(integer);

        Methode methode = new Methode("modifier", false, parametres, null);

        List<Methode> methodes = new ArrayList<>();
        methodes.add(methode);

        Classe classe = new Classe(
                "Personne",
                "Personne.java",
                true,
                null,
                methodes,
                new ArrayList<>()
        );

        List<String> resultat = classe.getStringMethodes();

        assertEquals(1, resultat.size());
        assertEquals("modifier(String, Integer) : void", resultat.get(0));
    }

    @Test
    public void testGetStringMethodesConstructeur() {
        Classe string = new Classe("String", "String.java", true, null, new ArrayList<>(), new ArrayList<>());

        List<Classe> parametres = new ArrayList<>();
        parametres.add(string);

        Methode constructeur = new Methode("Personne", true, parametres, null);

        List<Methode> methodes = new ArrayList<>();
        methodes.add(constructeur);

        Classe classe = new Classe(
                "Personne",
                "Personne.java",
                true,
                null,
                methodes,
                new ArrayList<>()
        );

        List<String> resultat = classe.getStringMethodes();

        assertEquals(1, resultat.size());
        assertEquals("Personne(String)", resultat.get(0));
    }

    @Test
    public void testObserverEstNotifie() {
        Classe classe = new Classe(
                "Personne",
                "Personne.java",
                true,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );

        ObservateurTest observateur = new ObservateurTest();

        classe.enregistrer(observateur);
        classe.notifier();

        assertTrue(observateur.aEteActualise);
        assertSame(classe, observateur.sujetRecu);
    }

    @Test
    public void testObserverSupprimeNestPlusNotifie() {
        Classe classe = new Classe(
                "Personne",
                "Personne.java",
                true,
                null,
                new ArrayList<>(),
                new ArrayList<>()
        );

        ObservateurTest observateur = new ObservateurTest();

        classe.enregistrer(observateur);
        classe.supprimer(observateur);
        classe.notifier();

        assertFalse(observateur.aEteActualise);
        assertNull(observateur.sujetRecu);
    }

    private static class ObservateurTest implements Observateur {
        private boolean aEteActualise = false;
        private Sujet sujetRecu = null;

        @Override
        public void actualiser(Sujet sujet) {
            this.aEteActualise = true;
            this.sujetRecu = sujet;
        }
    }
}