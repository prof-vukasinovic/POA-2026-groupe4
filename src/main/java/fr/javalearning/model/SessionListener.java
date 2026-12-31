package fr.javalearning.model;

/**
 *  Ecouteur de la session qui est prévenu quand on doit mettre à jour l'utilisateur connecté
 */
public interface SessionListener {
	/**
	 * Méthode appelée à la connexion, déconnexion, et quand l'utilisateur connecté doit être mis à jour (pour maj le score par exemple)
	 * @param utilisateur utilisateur connecté, null si personne n'est connecté
	 */
	void utilisateurChange(Utilisateur utilisateur);
}
