package fr.javalearning.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.javalearning.model.AuthentificationException;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.InMemoryUtilisateurRepository;
import fr.javalearning.model.QCM;

public class EnregistreurResultatsTest {
	private GestionnaireUtilisateurs gestionnaire;
    private EnregistreurResultats enregistreur;

    @BeforeEach
    void setUp() throws AuthentificationException {
        gestionnaire = new GestionnaireUtilisateurs(new InMemoryUtilisateurRepository());
        gestionnaire.inscrire("alex", "1234");
        gestionnaire.connecter("alex", "1234");
        enregistreur = new EnregistreurResultats(gestionnaire);
    }

    private QCM creerQCM(String id) {
        return new QCM(
                id,
                "Quels sont les types primitifs ?",
                "Indice",
                "int et boolean sont primitifs.",
                10,
                Arrays.asList("int", "String", "boolean", "double"),
                Arrays.asList("int", "boolean", "double"));
    }

    @Test
    void uneReussiteEstEnregistreeAvecLesPointsGagnes() {
        enregistreur.questionTerminee(creerQCM("q1"), true, 5);

        assertEquals(5, gestionnaire.getUtilisateurCourant().getScoreTotal());
        assertTrue(gestionnaire.getUtilisateurCourant().aReussi("q1"));
    }

    @Test
    void unEchecNEnregistreRien() {
        enregistreur.questionTerminee(creerQCM("q1"), false, 0);

        assertEquals(0, gestionnaire.getUtilisateurCourant().getScoreTotal());
        assertFalse(gestionnaire.getUtilisateurCourant().aReussi("q1"));
    }

    @Test
    void refaireUneQuestionDejaReussieNeRapportePasDePoints() {
        enregistreur.questionTerminee(creerQCM("q1"), true, 10);
        enregistreur.questionTerminee(creerQCM("q1"), true, 10);

        assertEquals(10, gestionnaire.getUtilisateurCourant().getScoreTotal());
    }
}
