package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MotDePasseHasherTest {
	@Test
	void hashConnuPour1234() {
		assertEquals("03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4",
				MotDePasseHasher.hasher("1234"));
	}

	@Test
	void memeMotDePasseDonneMemeHash() {
		assertEquals(MotDePasseHasher.hasher("abc"), MotDePasseHasher.hasher("abc"));
	}

	@Test
	void motsDePasseDifferentsDonnentHashDifferents() {
		assertNotEquals(MotDePasseHasher.hasher("abc"), MotDePasseHasher.hasher("abd"));
	}

	@Test
	void verifierAccepteLeBonMotDePasse() {
		String hash = MotDePasseHasher.hasher("secret");
		assertTrue(MotDePasseHasher.verifier("secret", hash));
		assertFalse(MotDePasseHasher.verifier("autre", hash));
	}
}
