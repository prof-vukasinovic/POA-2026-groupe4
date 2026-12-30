package fr.javalearning.controller;

import fr.javalearning.model.AuthentificationException;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.Utilisateur;
import fr.javalearning.view.ConnexionView;
import fr.javalearning.view.InscriptionView;

/**
 * Controller des comptes. Relie les pages de connexion et d'inscription (view)
 * au gestionnaire des utilisateurs (model)
 */
public class UtilisateurController {
	private final GestionnaireUtilisateurs gestionnaire;
	private final ConnexionView connexionView;
	private final InscriptionView inscriptionView;
	private final UtilisateurNavigationListener navigation;

	/**
	 * @param gestionnaire    logique de gestion des comptes
	 * @param connexionView   page de connexion
	 * @param inscriptionView page d'inscription
	 * @param navigation      reçoit les événements de navigaation
	 */
	public UtilisateurController(GestionnaireUtilisateurs gestionnaire, ConnexionView connexionView,
			InscriptionView inscriptionView, UtilisateurNavigationListener navigation) {
		this.gestionnaire = gestionnaire;
		this.connexionView = connexionView;
		this.inscriptionView = inscriptionView;
		this.navigation = navigation;

		connexionView.ajouterConnexionListener(e -> connexion());
		connexionView.ajouterInscriptionListener(e -> versInscription());
		inscriptionView.ajouterInscriptionListener(e -> inscription());
		inscriptionView.ajouterRetourListener(e -> versConnexion());
	}

	/**
	 * Lance la connexion sur le gestionnaire, met à jour la page, et informe le
	 * listener (ou erreur si échec de connexion)
	 */
	private void connexion() {
		try {
			Utilisateur utilisateur = gestionnaire.connecter(connexionView.getPseudo(), connexionView.getMotDePasse());
			connexionView.reinitialiser();
			navigation.connexionReussie(utilisateur);
		} catch (AuthentificationException e) {
			connexionView.afficherErreur(e.getMessage());
		}
	}

	/**
	 * Récupère les entrées dans la vue, lance l'inscription sur le gestionnaire,
	 * met à jour la page, et informe le listener (ou erreur si échec)
	 */
	private void inscription() {
		String pseudo = inscriptionView.getPseudo();
		String motDePasse = inscriptionView.getMotDePasse();
		if (!motDePasse.equals(inscriptionView.getConfirmation())) {
			inscriptionView.afficherErreur("Les mots de passe ne correspondent pas.");
			return;
		}
		try {
			gestionnaire.inscrire(pseudo, motDePasse);
			Utilisateur utilisateur = gestionnaire.connecter(pseudo, motDePasse);
			inscriptionView.reinitialiser();
			navigation.connexionReussie(utilisateur);
		} catch (AuthentificationException e) {
			inscriptionView.afficherErreur(e.getMessage());
		}
	}

	/**
	 * Déconnecte l'utilisateur et met à jour les pages (appelé par la page de
	 * gestion des profil.
	 */
	public void deconnexion() {
		gestionnaire.deconnecter();
		connexionView.reinitialiser();
		inscriptionView.reinitialiser();
		navigation.deconnexionEffectuee();
	}

	/**
	 * Informe l'écouteur que l'on veut aller sur la page d'inscription (page remise à zéro au préalable)
	 */
	private void versInscription() {
		inscriptionView.reinitialiser();
		navigation.versInscription();
	}

	/**
	 * Informe l'écouteur que l'on veut aller sur la page de connexion (page remise à zéro au préalable)
	 */
	private void versConnexion() {
		connexionView.reinitialiser();
		navigation.versConnexion();
	}
}
