package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Test qui s'assure qu'entre deux lancement, on retrouve bien la progression d'un joueur
 */
public class ProgressionPersistanceTest {
	@TempDir
    Path dossier;

    @Test
    void scoreEtProgressionSontRetrouvesAuProchainLancement() throws AuthentificationException {
        Path fichier = dossier.resolve("comptes.json");

        GestionnaireUtilisateurs premierLancement =
                new GestionnaireUtilisateurs(new JsonUtilisateurRepository(fichier));
        premierLancement.inscrire("alex", "1234");
        premierLancement.connecter("alex", "1234");
        premierLancement.enregistrerReussite("q1", 10);
        premierLancement.enregistrerReussite("q2", 5);

        GestionnaireUtilisateurs secondLancement =
                new GestionnaireUtilisateurs(new JsonUtilisateurRepository(fichier));
        Utilisateur retrouve = secondLancement.connecter("alex", "1234");

        assertEquals(15, retrouve.getScoreTotal());
        assertTrue(retrouve.aReussi("q1"));
        assertTrue(retrouve.aReussi("q2"));
    }
}
