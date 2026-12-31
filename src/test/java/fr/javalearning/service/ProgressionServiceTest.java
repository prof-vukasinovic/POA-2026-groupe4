package fr.javalearning.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.javalearning.model.AuthentificationException;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.InMemoryUtilisateurRepository;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;
import fr.javalearning.model.Question;
import fr.javalearning.model.ResultatExercice;

public class ProgressionServiceTest {
	private List<Niveau> niveaux;
	private GestionnaireUtilisateurs gestionnaire;
	private ProgressionService service;

	@BeforeEach
	void setUp() throws AuthentificationException {
		niveaux = NiveauLoader.chargerTous();
		gestionnaire = new GestionnaireUtilisateurs(new InMemoryUtilisateurRepository());
		service = new ProgressionService(gestionnaire, niveaux);
		gestionnaire.inscrire("alex", "1234");
		gestionnaire.inscrire("rama", "abcd");
	}

	// L'utilisateur connecté a les 1ères nbQuestions du niveau qui deviennent
	// "réussies"
	private void reussir(int indexNiveau, int nbQuestions) {
		List<Question> questions = niveaux.get(indexNiveau).getQuestions();
		for (int i = 0; i < nbQuestions; i++) {
			gestionnaire.enregistrerReussite(questions.get(i).getId(), 10);
		}
	}

	// Nombre minimal de questions à réussir pour terminer le niveau
	private int nbPourTerminer(int indexNiveau) {
		int total = niveaux.get(indexNiveau).getNbQuestions();
		for (int k = 0; k <= total; k++) {
			if (k * 100 / total >= ResultatExercice.SEUIL_REUSSITE) {
				return k;
			}
		}
		return total;
	}

	@Test
	void sansUtilisateurSeulLePremierNiveauEstDebloque() {
		assertTrue(service.estDebloque(0));
		assertFalse(service.estDebloque(1));
		assertEquals(0, service.getPourcentage(0));
		assertFalse(service.estTermine(0));
	}

	@Test
	void sousLeSeuilLeNiveauNEstPasTermine() throws AuthentificationException {
		gestionnaire.connecter("alex", "1234");

		reussir(0, nbPourTerminer(0) - 1);

		assertFalse(service.estTermine(0));
		assertFalse(service.estDebloque(1));
	}

	@Test
	void auSeuilLeNiveauEstTermineEtLeSuivantDebloque() throws AuthentificationException {
		gestionnaire.connecter("alex", "1234");

		reussir(0, nbPourTerminer(0));

		assertTrue(service.estTermine(0));
		assertTrue(service.getPourcentage(0) >= ResultatExercice.SEUIL_REUSSITE);
		assertTrue(service.estDebloque(1));
		assertFalse(service.estDebloque(2));
		assertEquals(1, service.getNbNiveauxTermines());
	}

	@Test
	void laProgressionEstPropreAChaqueUtilisateur() throws AuthentificationException {
		gestionnaire.connecter("alex", "1234");
		reussir(0, nbPourTerminer(0));

		gestionnaire.connecter("rama", "abcd");

		assertFalse(service.estTermine(0));
		assertFalse(service.estDebloque(1));
		assertEquals(0, service.getNbNiveauxTermines());
	}

	@Test
	void niveauInexistantEstRefuse() {
		assertThrows(IndexOutOfBoundsException.class, () -> service.estTermine(99));
	}
}
