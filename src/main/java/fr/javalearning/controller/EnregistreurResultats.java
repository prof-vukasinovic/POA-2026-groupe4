package fr.javalearning.controller;

import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.Question;

/**
 * Reçoit les résultats des questions et les enregistre pour l'utilisateur connecté
 */
public class EnregistreurResultats implements ResultatListener{
	private final GestionnaireUtilisateurs gestionnaire;

    /**
     * @param gestionnaire gestionnaire des comptes et de leurs informations
     */
    public EnregistreurResultats(GestionnaireUtilisateurs gestionnaire) {
        this.gestionnaire = gestionnaire;
    }

    @Override
    public void questionTerminee(Question question, boolean reussie, int points) {
        if (reussie) {
            gestionnaire.enregistrerReussite(question.getId(), points);
        }
    }
}
