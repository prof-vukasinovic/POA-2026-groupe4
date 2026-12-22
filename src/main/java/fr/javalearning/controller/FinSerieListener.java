package fr.javalearning.controller;

import fr.javalearning.model.ResultatExercice;

// Pattern Observer : prévenu à la fin de la série (progression d'Alexandre)
public interface FinSerieListener {

    void serieTerminee(ResultatExercice resultat);
}