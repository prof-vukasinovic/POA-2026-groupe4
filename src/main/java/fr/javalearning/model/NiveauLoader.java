package fr.javalearning.model;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

// Charge les niveaux depuis les fichiers json (src/main/resources/niveaux/)
public class NiveauLoader {

    private static final Logger logger = LogManager.getLogger(NiveauLoader.class);

    // la liste des fichiers, si on ajoute un niveau on le met ici
    private static final String[] FICHIERS_NIVEAUX = {
            "/niveaux/niveau1.json",
            "/niveaux/niveau2.json",
            "/niveaux/niveau3.json",
            "/niveaux/niveau4.json",
            "/niveaux/niveau5.json",
            "/niveaux/niveau6.json"
    };

    // Charge un niveau, ex : chargerNiveau("/niveaux/niveau1.json")
    // retourne null si le fichier n'existe pas ou s'il est mal écrit
    public static Niveau chargerNiveau(String chemin) {
        InputStream flux = NiveauLoader.class.getResourceAsStream(chemin);
        if (flux == null) {
            logger.error("Fichier introuvable : {}", chemin);
            return null;
        }

        // le try avec parenthèses ferme le fichier tout seul à la fin
        try (Reader lecteur = new InputStreamReader(flux, StandardCharsets.UTF_8)) {
            JsonObject racine = JsonParser.parseReader(lecteur).getAsJsonObject();

            String id = racine.get("id").getAsString();
            String titre = racine.get("titre").getAsString();
            Niveau niveau = new Niveau(id, titre);

            // chaque question est créée par la factory
            JsonArray questions = racine.getAsJsonArray("questions");
            for (JsonElement element : questions) {
                Question question = QuestionFactory.creer(element.getAsJsonObject());
                if (question != null) {
                    niveau.ajouterQuestion(question);
                }
            }

            logger.info("Niveau chargé : {} ({} questions)", titre, niveau.getNbQuestions());
            return niveau;

        } catch (Exception e) {
            logger.error("Erreur en lisant {} : {}", chemin, e.getMessage());
            return null;
        }
    }

    // Charge tous les niveaux (utilisé par le parcours de Taha)
    public static List<Niveau> chargerTous() {
        List<Niveau> niveaux = new ArrayList<>();
        for (String fichier : FICHIERS_NIVEAUX) {
            Niveau niveau = chargerNiveau(fichier);
            if (niveau != null) {
                niveaux.add(niveau);
            }
        }
        return niveaux;
    }
}
