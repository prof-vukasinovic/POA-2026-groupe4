package fr.javalearning.controller;

import fr.javalearning.model.Question;

// Pattern Observer : prévenu après chaque question
public interface ResultatListener {

	/**
	 * Méthode appelée quand une question est finie
	 * 
	 * @param question question terminée
	 * @param reussie true si réussie, false sinon
	 * @param points points gagnés, 0 si mauvaise réponse
	 */
	void questionTerminee(Question question, boolean reussie, int points);
}