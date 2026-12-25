
package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

// Tests du chargement des vrais fichiers json
class NiveauLoaderTest {

    @Test
    void testChargerNiveau1() {
        Niveau niveau = NiveauLoader.chargerNiveau("/niveaux/niveau1.json");
        assertNotNull(niveau);
        assertEquals("niveau1", niveau.getId());

        // 5 textes à trous + 5 QCM
        assertEquals(10, niveau.getNbQuestions());
        assertEquals(100, niveau.getScoreMax());
    }

    @Test
    void testPremiereQuestion() {
        Niveau niveau = NiveauLoader.chargerNiveau("/niveaux/niveau1.json");
        Question q = niveau.getQuestion(0);

        assertTrue(q instanceof QuestionATrous);
        assertTrue(q.verifierReponse(Arrays.asList("int")));
        assertFalse(q.getExplication().isEmpty());
    }

    @Test
    void testFichierIntrouvable() {
        assertNull(NiveauLoader.chargerNiveau("/niveaux/existe_pas.json"));
    }

    @Test
    void testChargerTous() {
        List<Niveau> niveaux = NiveauLoader.chargerTous();
        assertEquals(6, niveaux.size());
    }

    @Test
    void testChaqueNiveau() {
        // Chaque niveau : 5 textes à trous et 5 QCM
        for (Niveau niveau : NiveauLoader.chargerTous()) {

            assertEquals(10, niveau.getNbQuestions());
            assertEquals(100, niveau.getScoreMax());

            int nbTrous = 0;

            for (Question q : niveau.getQuestions()) {
                if (q instanceof QuestionATrous) {
                    nbTrous++;
                }

                assertFalse(q.getIndice().isEmpty());
                assertFalse(q.getExplication().isEmpty());
            }

            assertEquals(5, nbTrous);
        }
    }

    @Test
    void testIdDifferents() {
        // Deux questions ne doivent pas avoir le même id
        List<String> ids = new ArrayList<>();

        for (Niveau niveau : NiveauLoader.chargerTous()) {
            for (Question q : niveau.getQuestions()) {
                assertFalse(ids.contains(q.getId()));
                ids.add(q.getId());
            }
        }
    }
}
