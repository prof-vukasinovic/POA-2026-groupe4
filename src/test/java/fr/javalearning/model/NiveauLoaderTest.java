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
        assertEquals(5, niveau.getNbQuestions());
        assertEquals(50, niveau.getScoreMax());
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
        // chaque niveau : 5 exercices, 50 points, avec indice et explication
        for (Niveau niveau : NiveauLoader.chargerTous()) {
            assertEquals(5, niveau.getNbQuestions());
            assertEquals(50, niveau.getScoreMax());
            for (Question q : niveau.getQuestions()) {
                assertFalse(q.getIndice().isEmpty());
                assertFalse(q.getExplication().isEmpty());
            }
        }
    }

    @Test
    void testIdDifferents() {
        // deux questions ne doivent pas avoir le même id
        List<String> ids = new ArrayList<>();
        for (Niveau niveau : NiveauLoader.chargerTous()) {
            for (Question q : niveau.getQuestions()) {
                assertFalse(ids.contains(q.getId()));
                ids.add(q.getId());
            }
        }
    }
}