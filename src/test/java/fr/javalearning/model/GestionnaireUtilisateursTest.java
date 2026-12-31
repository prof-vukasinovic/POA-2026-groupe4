package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GestionnaireUtilisateursTest {
	private InMemoryUtilisateurRepository repository;
	private GestionnaireUtilisateurs gestionnaire;

	@BeforeEach
	void setUp() {
		repository = new InMemoryUtilisateurRepository();
		gestionnaire = new GestionnaireUtilisateurs(repository);
	}

	@Test
	void inscriptionCreeUnCompteConnectable() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		Utilisateur u = gestionnaire.connecter("alex", "1234");

		assertEquals("alex", u.getPseudo());
		assertSame(u, gestionnaire.getUtilisateurCourant());
	}

	@Test
	void inscriptionStockeUneEmpreinteEtPasLeMotDePasse() throws AuthentificationException {
		Utilisateur u = gestionnaire.inscrire("alex", "1234");

		assertNotEquals("1234", u.getMotDePasseHash());
		assertEquals(MotDePasseHasher.hasher("1234"), u.getMotDePasseHash());
	}

	@Test
	void inscriptionEstSauvegardee() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		assertEquals(1, repository.charger().size());
	}

	@Test
	void pseudoDejaPrisEstRefuse() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		AuthentificationException e = assertThrows(AuthentificationException.class,
				() -> gestionnaire.inscrire("ALEX", "autre"));

		assertEquals("Ce pseudo est déjà utilisé.", e.getMessage());
	}

	@Test
	void champsVidesSontRefuses() {
		assertThrows(AuthentificationException.class, () -> gestionnaire.connecter("", "1234"));
		assertThrows(AuthentificationException.class, () -> gestionnaire.connecter("alex", ""));
		assertThrows(AuthentificationException.class, () -> gestionnaire.inscrire("  ", "1234"));
	}

	@Test
	void pseudoInconnuEtMauvaisMotDePasseDonnentLeMemeMessage() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		AuthentificationException inconnu = assertThrows(AuthentificationException.class,
				() -> gestionnaire.connecter("zoe", "1234"));
		AuthentificationException mauvais = assertThrows(AuthentificationException.class,
				() -> gestionnaire.connecter("alex", "0000"));

		assertEquals(inconnu.getMessage(), mauvais.getMessage());
	}

	@Test
	void echecDeConnexionNeConnectePersonne() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		assertThrows(AuthentificationException.class, () -> gestionnaire.connecter("alex", "0000"));

		assertNull(gestionnaire.getUtilisateurCourant());
	}

	@Test
	void lesComptesSontRetrouvesAuRedemarrage() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");

		GestionnaireUtilisateurs relance = new GestionnaireUtilisateurs(repository);

		assertEquals("alex", relance.connecter("alex", "1234").getPseudo());
	}

	@Test
	void deconnexionRetireLUtilisateurCourant() throws AuthentificationException {
		gestionnaire.inscrire("alex", "1234");
		gestionnaire.connecter("alex", "1234");

		gestionnaire.deconnecter();

		assertNull(gestionnaire.getUtilisateurCourant());
	}
	
	@Test
    void reussiteEstAjouteeALUtilisateurConnecte() throws AuthentificationException {
        gestionnaire.inscrire("alex", "1234");
        gestionnaire.connecter("alex", "1234");

        assertTrue(gestionnaire.enregistrerReussite("q1", 10));

        assertEquals(10, gestionnaire.getUtilisateurCourant().getScoreTotal());
    }

    @Test
    void memeQuestionNeRapportePasDeuxFois() throws AuthentificationException {
        gestionnaire.inscrire("alex", "1234");
        gestionnaire.connecter("alex", "1234");

        gestionnaire.enregistrerReussite("q1", 10);

        assertFalse(gestionnaire.enregistrerReussite("q1", 10));
        assertEquals(10, gestionnaire.getUtilisateurCourant().getScoreTotal());
    }

    @Test
    void rienNEstEnregistreSiPersonneNEstConnecte() {
        assertFalse(gestionnaire.enregistrerReussite("q1", 10));
    }
    
    @Test
    void lesEcouteursSontPrevenusDeLaConnexionEtDeLaDeconnexion() throws AuthentificationException {
        List<Utilisateur> recus = new ArrayList<>();
        gestionnaire.ajouterListener(recus::add);
        gestionnaire.inscrire("alex", "1234");

        gestionnaire.connecter("alex", "1234");
        gestionnaire.deconnecter();

        assertEquals(2, recus.size());
        assertEquals("alex", recus.get(0).getPseudo());
        assertNull(recus.get(1));
    }

    @Test
    void lesEcouteursSontPrevenusQuandLeScoreChange() throws AuthentificationException {
        List<Utilisateur> recus = new ArrayList<>();
        gestionnaire.inscrire("alex", "1234");
        gestionnaire.connecter("alex", "1234");
        gestionnaire.ajouterListener(recus::add);

        gestionnaire.enregistrerReussite("q1", 10);

        assertEquals(1, recus.size());
    }

    @Test
    void unEcouteurRetireNEstPlusPrevenu() throws AuthentificationException {
        List<Utilisateur> recus = new ArrayList<>();
        SessionListener listener = recus::add;
        gestionnaire.ajouterListener(listener);
        gestionnaire.retirerListener(listener);
        gestionnaire.inscrire("alex", "1234");

        gestionnaire.connecter("alex", "1234");

        assertTrue(recus.isEmpty());
    }
}
