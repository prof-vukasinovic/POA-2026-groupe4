package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// Tests de ResultatExercice
class ResultatExerciceTest {

    @Test
    void testReussi() {
        // 30 sur 50 = 60 %, c'est juste assez
        ResultatExercice resultat = new ResultatExercice("niveau1", "TROUS", 30, 50);
        assertTrue(resultat.estReussi());
    }

    @Test
    void testPasReussi() {
        // 29 sur 50 = 58 %
        ResultatExercice resultat = new ResultatExercice("niveau1", "TROUS", 29, 50);
        assertFalse(resultat.estReussi());
    }

    @Test
    void testSerieVide() {
        ResultatExercice resultat = new ResultatExercice("niveau1", "TROUS", 0, 0);
        assertFalse(resultat.estReussi());
    }
}