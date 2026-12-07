package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Tests de QuestionATrous
// exemple : System.out.___("Bonjour")___  (trou 0 : println ou print, trou 1 : ;)
class QuestionATrousTest {

    private QuestionATrous question;

    // lancé avant chaque test
    @BeforeEach
    void setUp() {
        List<List<String>> reponses = Arrays.asList(
                Arrays.asList("println", "print"),
                Arrays.asList(";"));
        question = new QuestionATrous("q1", "Affiche Bonjour", 10, "indice", "explication",
                "System.out.___(\"Bonjour\")___", reponses);
    }

    @Test
    void testGetters() {
        assertEquals("indice", question.getIndice());
        assertEquals("explication", question.getExplication());
        assertEquals("TROUS", question.getType());
    }

    @Test
    void testNbTrous() {
        assertEquals(2, question.getNbTrous());
    }

    @Test
    void testMorceaux() {
        List<String> morceaux = question.getMorceaux();
        assertEquals(3, morceaux.size());
        assertEquals("System.out.", morceaux.get(0));
        assertEquals("(\"Bonjour\")", morceaux.get(1));
        assertEquals("", morceaux.get(2));
    }

    @Test
    void testBonneReponse() {
        assertTrue(question.verifierReponse(Arrays.asList("println", ";")));
    }

    @Test
    void testAutreBonneReponse() {
        assertTrue(question.verifierReponse(Arrays.asList("print", ";")));
    }

    @Test
    void testMauvaiseReponse() {
        assertFalse(question.verifierReponse(Arrays.asList("printf", ";")));
    }

    @Test
    void testEspaces() {
        assertTrue(question.verifierReponse(Arrays.asList("  println ", " ; ")));
    }

    @Test
    void testMajuscules() {
        assertFalse(question.verifierTrou(0, "Println"));
    }

    @Test
    void testTrouVide() {
        assertFalse(question.verifierTrou(0, ""));
        assertFalse(question.verifierTrou(0, "   "));
        assertFalse(question.verifierTrou(0, null));
    }

    @Test
    void testPasAssezDeReponses() {
        assertFalse(question.verifierReponse(Arrays.asList("println")));
    }

    @Test
    void testChaqueTrou() {
        boolean[] resultats = question.verifierChaqueTrou(Arrays.asList("println", ":"));
        assertTrue(resultats[0]);
        assertFalse(resultats[1]);
    }

    @Test
    void testCorrection() {
        assertEquals(Arrays.asList("println", ";"), question.getCorrection());
    }

    @Test
    void testErreurJson() {
        // 2 trous mais 1 seule réponse
        assertThrows(IllegalArgumentException.class, () ->
                new QuestionATrous("q2", "", 10, "", "", "___ et ___",
                        Arrays.asList(Arrays.asList("a"))));
    }
}