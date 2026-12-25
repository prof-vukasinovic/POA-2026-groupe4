
package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

class QCMTest {

    private QCM creerQCM() {
        return new QCM(
                "q1",
                "Quels sont les types primitifs ?",
                "Indice",
                "int et boolean sont primitifs.",
                10,
                Arrays.asList("int", "String", "boolean", "double"),
                Arrays.asList("int", "boolean", "double")
        );
    }

    @Test
    void testBonneReponse() {
        QCM qcm = creerQCM();

        assertTrue(qcm.verifierReponse(
                Arrays.asList("int", "boolean", "double")
        ));
    }

    @Test
    void testMauvaiseReponse() {
        QCM qcm = creerQCM();

        assertFalse(qcm.verifierReponse(
                Arrays.asList("int", "String")
        ));
    }

    @Test
    void testOrdreDesReponses() {
        QCM qcm = creerQCM();

        assertTrue(qcm.verifierReponse(
                Arrays.asList("double", "int", "boolean")
        ));
    }

    @Test
    void testReponseVide() {
        QCM qcm = creerQCM();

        assertFalse(qcm.verifierReponse(Collections.emptyList()));
    }

    @Test
    void testReponseNull() {
        QCM qcm = creerQCM();

        assertFalse(qcm.verifierReponse(null));
    }
}
