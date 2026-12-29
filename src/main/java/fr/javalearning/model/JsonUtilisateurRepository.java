package fr.javalearning.model;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

/**
 * Stocke les comptes dans un fichier JSON local
 */
public class JsonUtilisateurRepository implements UtilisateurRepository {
	private static final Logger LOGGER = LogManager.getLogger(JsonUtilisateurRepository.class);
	private static final Type TYPE_LISTE = new TypeToken<List<UtilisateurDto>>() {
	}.getType();

	private final Path fichier;
	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

	/**
	 * @param fichier chemin du fichier json des comptes
	 */
	public JsonUtilisateurRepository(Path fichier) {
		this.fichier = fichier;
	}

	/**
	 * @return le chemin par défaut : dossier perso/.java-learning
	 */
	public static Path cheminParDefaut() {
		return Path.of(System.getProperty("user.home"), ".java-learning", "utilisateurs.json");
	}

	@Override
	public List<Utilisateur> charger() {
		List<Utilisateur> resultat = new ArrayList<>();
		if (!Files.exists(fichier)) {
			LOGGER.info("Aucun fichier de comptes : {}", fichier);
			return resultat;
		}
		try (Reader reader = Files.newBufferedReader(fichier, StandardCharsets.UTF_8)) {
			List<UtilisateurDto> dtos = gson.fromJson(reader, TYPE_LISTE);
			if (dtos != null) {
				for (UtilisateurDto dto : dtos) {
					resultat.add(dto.versUtilisateur());
				}
			}
			LOGGER.info("{} compte(s) chargé(s)", resultat.size());
		} catch (IOException | JsonParseException e) {
			LOGGER.error("Lecture des comptes impossible : {}", fichier, e);
		}
		return resultat;
	}

	@Override
	public void sauvegarder(List<Utilisateur> utilisateurs) {
		List<UtilisateurDto> dtos = new ArrayList<>();
		for (Utilisateur u : utilisateurs) {
			dtos.add(new UtilisateurDto(u));
		}
		try {
			Files.createDirectories(fichier.toAbsolutePath().getParent());
			try (Writer writer = Files.newBufferedWriter(fichier, StandardCharsets.UTF_8)) {
				gson.toJson(dtos, TYPE_LISTE, writer);
			}
			LOGGER.info("{} compte(s) sauvegardé(s)", dtos.size());
		} catch (IOException e) {
			LOGGER.error("Écriture des comptes impossible : {}", fichier, e);
			throw new UncheckedIOException(e);
		}
	}

	/** Forme du compte dans le fichier JSON. */
	private static class UtilisateurDto {
		String id;
		String pseudo;
		String motDePasseHash;
		int scoreTotal;
		List<String> questionsReussies;

		UtilisateurDto(Utilisateur u) {
			this.id = u.getId();
			this.pseudo = u.getPseudo();
			this.motDePasseHash = u.getMotDePasseHash();
			this.scoreTotal = u.getScoreTotal();
			this.questionsReussies = new ArrayList<>(u.getQuestionsReussies());
		}

		Utilisateur versUtilisateur() {
			List<String> reussies = questionsReussies == null ? List.of() : questionsReussies;
			return new Utilisateur(id, pseudo, motDePasseHash, scoreTotal, new HashSet<>(reussies));
		}
	}

}
