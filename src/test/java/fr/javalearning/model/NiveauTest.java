package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

// Tests de Niveau
class NiveauTest {

    // crée une petite question à trous pour les tests
    private QuestionATrous creerQuestion(String id, int points) {
        return new QuestionATrous(id, "enonce", points, "", "", "___ x = 1;",
                Arrays.asList(Arrays.asList("int")));
    }

    @Test
    void testNiveauVide() {
        Niveau niveau = new Niveau("n0", "Vide");
        assertEquals(0, niveau.getNbQuestions());
        assertEquals(0, niveau.getScoreMax());
    }

    @Test
    void testAjouterQuestions() {
        Niveau niveau = new Niveau("n1", "Test");
        niveau.ajouterQuestion(creerQuestion("a", 10));
        niveau.ajouterQuestion(creerQuestion("b", 15));

        assertEquals(2, niveau.getNbQuestions());
        assertEquals(25, niveau.getScoreMax());
        assertEquals("b", niveau.getQuestion(1).getId());
    }

    @Test
    void testListeNonModifiable() {
        Niveau niveau = new Niveau("n1", "Test");
        // on ne doit pas pouvoir ajouter une question avec getQuestions()
        assertThrows(UnsupportedOperationException.class, () ->
                niveau.getQuestions().add(creerQuestion("c", 5)));
    }
}