package fr.javalearning.controller;

//Import des 3 méthodes de SwingTestUtils pour faire les tests pour facilement
import static fr.javalearning.controller.SwingTestUtils.bouton;
import static fr.javalearning.controller.SwingTestUtils.champMotDePasse;
import static fr.javalearning.controller.SwingTestUtils.champPseudo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.javalearning.model.AuthentificationException;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.InMemoryUtilisateurRepository;
import fr.javalearning.model.Utilisateur;
import fr.javalearning.view.ConnexionView;
import fr.javalearning.view.InscriptionView;

public class UtilisateurControllerTest {
	/**
	 * Faux écouteur pour les tests (enregistre les événéments)
	 */
	private static class NavigationEnregistree implements UtilisateurNavigationListener {
		Utilisateur utilisateurConnecte;
		int deconnexions;
		int versInscription;
		int versConnexion;

		@Override
		public void connexionReussie(Utilisateur utilisateur) {
			utilisateurConnecte = utilisateur;
		}

		@Override
		public void deconnexionEffectuee() {
			deconnexions++;
		}

		@Override
		public void versInscription() {
			versInscription++;
		}

		@Override
		public void versConnexion() {
			versConnexion++;
		}
	}

	private InMemoryUtilisateurRepository repository;
	private GestionnaireUtilisateurs gestionnaire;
	private ConnexionView connexionView;
	private InscriptionView inscriptionView;
	private NavigationEnregistree navigation;
	private UtilisateurController controleur;

	@BeforeEach
	void setUp() {
		repository = new InMemoryUtilisateurRepository();
		gestionnaire = new GestionnaireUtilisateurs(repository);
		connexionView = new ConnexionView();
		inscriptionView = new InscriptionView();
		navigation = new NavigationEnregistree();
		controleur = new UtilisateurController(gestionnaire, connexionView, inscriptionView, navigation);
	}

	private void saisirConnexion(String pseudo, String mdp) {
		champPseudo(connexionView).setText(pseudo);
		champMotDePasse(connexionView, 0).setText(mdp);
		bouton(connexionView, "Se connecter").doClick();
	}

	private void saisirInscription(String pseudo, String mdp, String confirmation) {
		champPseudo(inscriptionView).setText(pseudo);
		champMotDePasse(inscriptionView, 0).setText(mdp);
		champMotDePasse(inscriptionView, 1).setText(confirmation);
		bouton(inscriptionView, "Créer mon compte").doClick();
	}

	@Test
	void connexionReussieNotifieLaNavigation() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		saisirConnexion("alex", "1234");

		assertEquals("alex", navigation.utilisateurConnecte.getPseudo());
		assertEquals("", connexionView.getMessageErreur());
	}

	@Test
	void mauvaisMotDePasseAfficheUneErreur() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		saisirConnexion("alex", "0000");

		assertEquals("Pseudo ou mot de passe incorrect.", connexionView.getMessageErreur());
		assertNull(navigation.utilisateurConnecte);
	}

	@Test
	void champsVidesALaConnexionAfficheUneErreur() {
		saisirConnexion("", "");

		assertEquals("Veuillez remplir tous les champs.", connexionView.getMessageErreur());
		assertNull(navigation.utilisateurConnecte);
	}

	@Test
	void inscriptionCreeLeCompteEtConnecte() {
		saisirInscription("zoe", "abcd", "abcd");

		assertEquals(1, repository.charger().size());
		assertEquals("zoe", navigation.utilisateurConnecte.getPseudo());
	}

	@Test
	void confirmationDifferenteEstRefusee() {
		saisirInscription("zoe", "abcd", "abce");

		assertEquals("Les mots de passe ne correspondent pas.", inscriptionView.getMessageErreur());
		assertEquals(0, repository.charger().size());
		assertNull(navigation.utilisateurConnecte);
	}

	@Test
	void pseudoDejaPrisEstRefuse() throws AuthentificationException {
		gestionnaire.inscrire("zoe", "abcd");

		saisirInscription("zoe", "autre", "autre");

		assertEquals("Ce pseudo est déjà utilisé.", inscriptionView.getMessageErreur());
		assertNull(navigation.utilisateurConnecte);
	}

	@Test
	void deconnexionRetireLUtilisateurEtNotifie() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");
		saisirConnexion("alex", "1234");

		controleur.deconnexion();

		assertNull(gestionnaire.getUtilisateurCourant());
		assertEquals(1, navigation.deconnexions);
	}

	@Test
	void lesBoutonsDeNavigationNotifient() {
		bouton(connexionView, "Créer un compte").doClick();
		bouton(inscriptionView, "Retour").doClick();

		assertEquals(1, navigation.versInscription);
		assertEquals(1, navigation.versConnexion);
	}
}
