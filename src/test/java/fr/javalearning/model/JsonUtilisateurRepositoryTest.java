package fr.javalearning.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class JsonUtilisateurRepositoryTest {
	@TempDir
    Path dossier;

    @Test
    void fichierAbsentDonneListeVide() {
        var repo = new JsonUtilisateurRepository(dossier.resolve("comptes.json"));
        assertTrue(repo.charger().isEmpty());
    }

    @Test
    void sauvegarderPuisChargerRetrouveLesComptes() {
        Path fichier = dossier.resolve("data").resolve("comptes.json");
        Utilisateur u = new Utilisateur("u1", "alex", MotDePasseHasher.hasher("1234"));
        u.enregistrerReussite("q1", 10);
        new JsonUtilisateurRepository(fichier).sauvegarder(List.of(u));

        List<Utilisateur> charges = new JsonUtilisateurRepository(fichier).charger();

        assertEquals(1, charges.size());
        Utilisateur recharge = charges.get(0);
        assertEquals("alex", recharge.getPseudo());
        assertEquals(u.getMotDePasseHash(), recharge.getMotDePasseHash());
        assertEquals(10, recharge.getScoreTotal());
        assertTrue(recharge.aReussi("q1"));
    }

    @Test
    void leMotDePasseNEstJamaisEnClair() throws IOException {
        Path fichier = dossier.resolve("comptes.json");
        Utilisateur u = new Utilisateur("u1", "alex", MotDePasseHasher.hasher("motdepasse-secret"));
        new JsonUtilisateurRepository(fichier).sauvegarder(List.of(u));

        String contenu = Files.readString(fichier);

        assertFalse(contenu.contains("motdepasse-secret"));
    }
}
