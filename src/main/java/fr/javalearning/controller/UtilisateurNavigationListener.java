package fr.javalearning.controller;

import fr.javalearning.model.Utilisateur;

/**
 * Regroupe tous les événements du UtilisateurController Fait le lien entre la
 * partie gestion-utilisateur et l'interface générale (partie de Taha)
 */
public interface UtilisateurNavigationListener {
	/**
	 * Un utilisateur s'est connecté (soit connexion classique soit vient de
	 * s'incrire)
	 *
	 * @param utilisateur utilisateur connecté
	 */
	void connexionReussie(Utilisateur utilisateur);

	/** L'utilisateur s'est déconnecté. */
	void deconnexionEffectuee();

	/** L'utilisateur veut aller à la page d'inscription. */
	void versInscription();

	/** L'utilisateur veut aller sur la page de connexion. */
	void versConnexion();
}
