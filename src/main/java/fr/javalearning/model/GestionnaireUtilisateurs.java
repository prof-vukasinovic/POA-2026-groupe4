package fr.javalearning.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GestionnaireUtilisateurs {

	private static final Logger LOGGER = LogManager.getLogger(GestionnaireUtilisateurs.class);

	private final UtilisateurRepository repository;
	private final List<Utilisateur> comptes;
	private Utilisateur utilisateurCourant;
	private final List<SessionListener> listeners = new ArrayList<>();

	/**
	 * Charge les comptes existants depuis le stockage
	 * 
	 * @param repository stockage des comptes
	 */
	public GestionnaireUtilisateurs(UtilisateurRepository repository) {
		this.repository = repository;
		this.comptes = new ArrayList<>(repository.charger());
	}

	/**
	 * Créer un compte et l'enregistre, à condition que le pseudo soit unique
	 * 
	 * @param pseudo pseudo en entrée
	 * @param mdp    mdp en clair
	 * @return le compte créé
	 * @throws AuthentificationException si un champ est vide ou pseudo déjà pris
	 */
	public Utilisateur inscrire(String pseudo, String mdp) throws AuthentificationException {
		verifierChampsRemplis(pseudo, mdp);
		String pseudoPropre = pseudo.trim();
		if (trouverParPseudo(pseudoPropre) != null) {
			LOGGER.warn("Inscription refusée, pseudo déjà pris : {}", pseudoPropre);
			throw new AuthentificationException("Ce pseudo est déjà utilisé.");
		}
		Utilisateur nouveau = new Utilisateur(UUID.randomUUID().toString(), pseudoPropre, MotDePasseHasher.hasher(mdp));
		comptes.add(nouveau);
		sauvegarder();
		LOGGER.info("Compte créé : {}", pseudoPropre);
		return nouveau;
	}

	/**
	 * Connecte un utilisateur et le définit comme celui courant
	 * 
	 * @param pseudo pseudo en entrée
	 * @param mdp    mdp saisi
	 * @return l'utilisateur connecté
	 * @throws AuthentificationException si un champ est vide, ou si le pseudo/mdp
	 *                                   est incorrect
	 */
	public Utilisateur connecter(String pseudo, String mdp) throws AuthentificationException {
		verifierChampsRemplis(pseudo, mdp);
		Utilisateur utilisateur = trouverParPseudo(pseudo.trim());
		if (utilisateur == null || !MotDePasseHasher.verifier(mdp, utilisateur.getMotDePasseHash())) {
			LOGGER.warn("Échec de connexion pour le pseudo : {}", pseudo.trim());
			throw new AuthentificationException("Pseudo ou mot de passe incorrect.");
		}
		utilisateurCourant = utilisateur;
		notifierListeners(); //on informe les écouteurs qu'on a changé d'utilisateur
		LOGGER.info("Connexion de {}", utilisateur.getPseudo());
		return utilisateur;
	}

	/**
	 * @return l'utilisateur connecté, ou null si personne n'est connecté
	 */
	public Utilisateur getUtilisateurCourant() {
		return utilisateurCourant;
	}

	/**
	 * S'il y a un utilisateur courant, il est déconnecté
	 */
    public void deconnecter() {
        if (utilisateurCourant == null) {
            return;
        }
        LOGGER.info("Déconnexion de {}", utilisateurCourant.getPseudo());
        utilisateurCourant = null;
        notifierListeners(); //écouteurs informés
    }
	
	/**
	 * Enregistre la réussite d'un question par l'utilisateur connecté, puis sauvegarde
	 * 
	 * @param idQuestion id de la question réussie
	 * @param points pts gagnés
	 * @return true si les pts sont ajoutés, false si personne n'est connecté ou si la question a déjà été réussie
	 */
	public boolean enregistrerReussite(String idQuestion, int points) {
        if (utilisateurCourant == null) {
            LOGGER.warn("Résultat ignoré, aucun utilisateur connecté (question {})", idQuestion);
            return false;
        }
        if (utilisateurCourant.aReussi(idQuestion)) {
            return false;
        }
        utilisateurCourant.enregistrerReussite(idQuestion, points);
        sauvegarder();
        notifierListeners(); //écouteurs informés
        LOGGER.info("Question {} réussie par {} (+{} points)",
                idQuestion, utilisateurCourant.getPseudo(), points);
        return true;
    }

	/**
	 * Sauvegarde tous les comptes : appelé après tout changement
	 */
	public void sauvegarder() {
		repository.sauvegarder(comptes);
	}

	/**
	 * Lève Authentification Exception si le pseudo ou le mdp est/sont vide ou null
	 * 
	 * @param pseudo pseudo à vérifier
	 * @param mdp    mdp à vérifier
	 * @throws AuthentificationException Exception créée pour gérer ce cas
	 */
	private void verifierChampsRemplis(String pseudo, String mdp) throws AuthentificationException {
		if (pseudo == null || pseudo.isBlank() || mdp == null || mdp.isBlank()) {
			throw new AuthentificationException("Veuillez remplir tous les champs.");
		}
	}

	/**
	 * 
	 * Cherche un utilisateur à partir d'un pseudo
	 * 
	 * @param pseudo pseudo de l'utilisateur qu'on cherche
	 * @return l'utilisateur en question, ou null s'il n'existe pas
	 */
	private Utilisateur trouverParPseudo(String pseudo) {
		for (Utilisateur u : comptes) {
			if (u.getPseudo().equalsIgnoreCase(pseudo)) {
				return u;
			}
		}
		return null;
	}
	
	/**
	 * Ajoute un écouteur aux changements de session
	 * 
	 * @param listener écouteur à prévenir
	 */
	public void ajouterListener(SessionListener listener) {
        listeners.add(listener);
    }
	
	/**
	 * Enlève un écouteur
	 * 
	 * @param listener écouteur à retirer
	 */
	public void retirerListener(SessionListener listener) {
        listeners.remove(listener);
    }
	
	/**
	 * informe tous les listeners qu'il y a un changement d'utilisateur
	 */
	private void notifierListeners() {
        for (SessionListener listener : new ArrayList<>(listeners)) {
            listener.utilisateurChange(utilisateurCourant);
        }
    }
}
