package fr.javalearning.controller;

import fr.javalearning.model.Question;

// Pattern Observer : prévenu après chaque question
public interface ResultatListener {

    void questionTerminee(Question question, boolean reussie);
}