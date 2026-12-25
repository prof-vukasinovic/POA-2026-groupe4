package fr.javalearning.view;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.*;

import fr.javalearning.controller.QuestionATrousController;
import fr.javalearning.model.*;

// Tests du contrôleur : on vérifie les points gagnés
class QuestionATrousControllerTest {

    private QuestionATrousView vue;
    private QuestionATrousController controleur;

    // avant chaque test : un niveau avec une question, la réponse est "int"
    @BeforeEach
    void setUp() {
        List<List<String>> reponses = List.of(List.of("int"));
        Niveau niveau = new Niveau("test", "Niveau test");
        niveau.ajouterQuestion(new QuestionATrous("t1", "Un entier", 10, "indice", "explication", "___ x = 1;", reponses));

        vue = new QuestionATrousView();
        controleur = new QuestionATrousController(niveau, vue);
    }

    // écrit la réponse et clique sur Valider
    private void repondre(String reponse) {
        vue.getZonesSaisie().get(0).setText(reponse);
        vue.getBoutonValider().doClick();
    }

    @Test
    void testPremierEssai() {
        repondre("int");
        assertEquals(10, controleur.getScore());
    }

    @Test
    void testDeuxiemeEssai() {
        repondre("String");
        repondre("int");
        assertEquals(5, controleur.getScore());
    }

    @Test
    void testDeuxErreurs() {
        repondre("String");
        repondre("char");
        assertEquals(0, controleur.getScore());
    }

    @Test
    void testAvecIndice() {
        vue.getBoutonIndice().doClick();
        repondre("int");
        assertEquals(3, controleur.getScore());
    }
}