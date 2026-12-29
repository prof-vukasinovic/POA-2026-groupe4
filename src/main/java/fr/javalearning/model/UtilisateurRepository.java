package fr.javalearning.model;

import java.util.List;

/**
 * Stockage les comptes utilisateurs
 * Avec le pattern Strategy : on ne sait pas comment
 */
public interface UtilisateurRepository {
	/**
	 * Charge l'ensemble des comptes sauvegardés
	 * 
	 * @return la liste des comptes, ou rien si aucun sauvegardé
	 */
	List<Utilisateur> charger();
	
	
	/**
	 * Enregistre l'ensemble des comptes
	 * 
	 * @param utilisateurs les comptes à enregistrer
	 */
	void sauvegarder(List<Utilisateur> utilisateurs);
}
