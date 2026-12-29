package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UtilisateurTest {
	private Utilisateur utilisateur;

	@BeforeEach
	void setUp() {
		utilisateur = new Utilisateur("u1", "ramakichenane", "hash1234");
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

	@Test
	void constructeurDeRechargementRestitueLeBonEtat() {
		Utilisateur recharge = new Utilisateur("u1", "ramakichenane", "h", 15, Set.of("q1", "q2"));

		assertEquals(15, recharge.getScoreTotal());
		assertTrue(recharge.aReussi("q1"));
		assertTrue(recharge.aReussi("q2"));
		assertFalse(recharge.aReussi("q3"));
	}
	
	@Test
	void questionNeRapportePasPlusDePointAuRechargement() {
		Utilisateur recharge = new Utilisateur("u1", "ramakichenane", "h", 15, Set.of("q1", "q2"));
		
		recharge.enregistrerReussite("q1", 10);
		
		assertEquals(15, recharge.getScoreTotal());
	}
}
