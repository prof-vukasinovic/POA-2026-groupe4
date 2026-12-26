
package fr.javalearning.service;

import fr.javalearning.model.Question;

public class ScoreService {

    public int calculerPoints(
            Question question,
            int nombreTentatives,
            boolean indiceUtilise
    ) {

        if (question == null || nombreTentatives <= 0) {
            return 0;
        }

        if (indiceUtilise) {
            return 3;
        }

        if (nombreTentatives == 1) {
            return 10;
        }

        if (nombreTentatives == 2) {
            return 5;
        }

        return 0;
    }
}
