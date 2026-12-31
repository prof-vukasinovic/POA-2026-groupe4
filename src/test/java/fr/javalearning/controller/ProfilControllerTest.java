package fr.javalearning.controller;

import static fr.javalearning.controller.SwingTestUtils.bouton;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.javalearning.model.AuthentificationException;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.InMemoryUtilisateurRepository;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;
import fr.javalearning.model.Utilisateur;
import fr.javalearning.service.ProgressionService;
import fr.javalearning.view.ConnexionView;
import fr.javalearning.view.InscriptionView;
import fr.javalearning.view.ProfilView;

public class ProfilControllerTest {
	/**
	 * Faux écouteur qui ne sert qu'à compter les déconnexions
	 */
	private static class NavigationEnregistree implements UtilisateurNavigationListener {
		int deconnexions;

		@Override
		public void connexionReussie(Utilisateur utilisateur) {
		}

		@Override
		public void deconnexionEffectuee() {
			deconnexions++;
		}

		@Override
		public void versInscription() {
		}

		@Override
		public void versConnexion() {
		}
	}

	private List<Niveau> niveaux;
	private GestionnaireUtilisateurs gestionnaire;
	private ProgressionService progression;
	private ProfilView vue;
	private NavigationEnregistree navigation;

	@BeforeEach
	void setUp() throws AuthentificationException {
		niveaux = NiveauLoader.chargerTous();
		gestionnaire = new GestionnaireUtilisateurs(new InMemoryUtilisateurRepository());
		progression = new ProgressionService(gestionnaire, niveaux);
		vue = new ProfilView();
		navigation = new NavigationEnregistree();
		UtilisateurController utilisateurController = new UtilisateurController(gestionnaire, new ConnexionView(),
				new InscriptionView(), navigation);
		new ProfilController(gestionnaire, progression, vue, utilisateurController);
		gestionnaire.inscrire("alex", "1234");
	}

	@Test
	void sansUtilisateurLeProfilEstVide() {
		assertEquals("Aucun utilisateur connecté", vue.getTextePseudo());
	}

	@Test
	void connexionAfficheLeProfil() throws AuthentificationException {
		gestionnaire.connecter("alex", "1234");

		assertEquals("alex", vue.getTextePseudo());
		assertEquals("Score total : 0 pts", vue.getTexteScore());
		assertEquals("Questions réussies : 0", vue.getTexteQuestions());
		assertEquals("Niveaux terminés : 0 / " + progression.getNbNiveaux(), vue.getTexteNiveaux());
	}

	@Test
	void profilSeMetAJourApresUneReussite() throws AuthentificationException {
		gestionnaire.connecter("alex", "1234");

		gestionnaire.enregistrerReussite(niveaux.get(0).getQuestion(0).getId(), 10);

		assertEquals("Score total : 10 pts", vue.getTexteScore());
		assertEquals("Questions réussies : 1", vue.getTexteQuestions());
	}

	@Test
	void boutonDeconnexionDeconnecteEtVideLeProfil() throws AuthentificationException {
		gestionnaire.connecter("alex", "1234");

		bouton(vue, "Se déconnecter").doClick();

		assertNull(gestionnaire.getUtilisateurCourant());
		assertEquals("Aucun utilisateur connecté", vue.getTextePseudo());
		assertEquals(1, navigation.deconnexions);
	}
}
