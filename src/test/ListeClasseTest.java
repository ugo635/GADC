import com.me.gadc.modeles.Classe;
import com.me.gadc.modeles.ListeClasse;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class ListeClasseTest {

    @Test
    public void testConstructeurListeVide() {
        ListeClasse listeClasse = new ListeClasse();

        assertNotNull(listeClasse.getClasses());
        assertTrue(listeClasse.getClasses().isEmpty());
    }

    @Test
    public void testAjouterClasse() {
        ListeClasse listeClasse = new ListeClasse();

        Classe personne = new Classe(
                "Personne",
                "Personne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        listeClasse.ajouterClasse(personne);

        assertEquals(1, listeClasse.getClasses().size());
        assertEquals("Personne", listeClasse.getClasses().get(0).getNom());
    }

    @Test
    public void testSupprimerClasse() {
        ListeClasse listeClasse = new ListeClasse();

        Classe personne = new Classe(
                "Personne",
                "Personne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        listeClasse.ajouterClasse(personne);
        listeClasse.supprimerClasse(personne);

        assertTrue(listeClasse.getClasses().isEmpty());
    }

    @Test
    public void testGetClassesRetourneUneCopie() {
        ListeClasse listeClasse = new ListeClasse();

        Classe personne = new Classe(
                "Personne",
                "Personne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        listeClasse.ajouterClasse(personne);

        listeClasse.getClasses().clear();

        assertEquals(1, listeClasse.getClasses().size());
    }

    @Test
    public void testTrouverClasseParNom() {
        ListeClasse listeClasse = new ListeClasse();

        Classe personne = new Classe(
                "Personne",
                "Personne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        Classe voiture = new Classe(
                "Voiture",
                "Voiture.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        listeClasse.ajouterClasse(personne);
        listeClasse.ajouterClasse(voiture);

        Classe resultat = listeClasse.trouverClasseParNom("Voiture");

        assertNotNull(resultat);
        assertEquals("Voiture", resultat.getNom());
    }

    @Test
    public void testTrouverClasseParNomInexistant() {
        ListeClasse listeClasse = new ListeClasse();

        Classe resultat = listeClasse.trouverClasseParNom("Inconnue");

        assertNull(resultat);
    }

    @Test
    public void testAjouterClasseNull() {
        ListeClasse listeClasse = new ListeClasse();

        listeClasse.ajouterClasse(null);

        assertTrue(listeClasse.getClasses().isEmpty());
    }

    @Test
    public void testAjouterClasseDoublon() {
        ListeClasse listeClasse = new ListeClasse();

        Classe personne1 = new Classe(
                "Personne",
                "Personne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        Classe personne2 = new Classe(
                "Personne",
                "AutrePersonne.java",
                true,
                new HashMap<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        listeClasse.ajouterClasse(personne1);
        listeClasse.ajouterClasse(personne2);

        assertEquals(1, listeClasse.getClasses().size());
    }
}