package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UtilisateurTest {
	private Utilisateur utilisateur;
	
	@BeforeEach
	void setUp() {
		utilisateur = new Utilisateur("u1", "ramakichenane","hash1234");
	}
	
	@Test
	void nouvelUtilisateurAZeroPoint() {
		assertEquals(0, utilisateur.getScoreTotal());
		assertTrue(utilisateur.getQuestionsReussies().isEmpty());
	}
	
	@Test
	void reussiteAjouteLesPoints() {
		utilisateur.enregistrerReussite("q1", 10);
		assertEquals(10, utilisateur.getScoreTotal());
		assertTrue(utilisateur.aReussi("q1"));
	}
	
	@Test
	void memeQuestionNeCompteQuUneFois() {
		utilisateur.enregistrerReussite("q1", 10);
		utilisateur.enregistrerReussite("q1", 10);
		assertEquals(10, utilisateur.getScoreTotal());
	}
}
