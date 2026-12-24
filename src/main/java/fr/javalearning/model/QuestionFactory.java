package fr.javalearning.model;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

// Pattern Factory : crée la bonne question à partir du json
// selon le champ "type" (TROUS ou QCM)
public class QuestionFactory {

    private static final Logger logger = LogManager.getLogger(QuestionFactory.class);

    // Retourne la question créée, ou null si le type est inconnu
    public static Question creer(JsonObject json) {
        String type = json.get("type").getAsString();

        switch (type) {
            case "TROUS":
                return creerQuestionATrous(json);

            case "QCM":
               return creerQCM(json);

            default:
                logger.warn("Type de question inconnu : {}", type);
                return null;
        }
    }

    // Lit les champs d'une question à trous dans le json
    private static QuestionATrous creerQuestionATrous(JsonObject json) {
        String id = json.get("id").getAsString();
        String enonce = json.get("enonce").getAsString();
        int points = json.get("points").getAsInt();

        // indice et explication ne sont pas obligatoires
        String indice = "";
        if (json.has("indice")) {
            indice = json.get("indice").getAsString();
        }
        String explication = "";
        if (json.has("explication")) {
            explication = json.get("explication").getAsString();
        }

        String texte = json.get("texte").getAsString();

        // "reponses" : [["println", "print"], [";"]] -> une liste par trou
        List<List<String>> reponses = new ArrayList<>();
        JsonArray tableauTrous = json.getAsJsonArray("reponses");
        for (JsonElement trou : tableauTrous) {
            List<String> possibles = new ArrayList<>();
            for (JsonElement reponse : trou.getAsJsonArray()) {
                possibles.add(reponse.getAsString());
            }
            reponses.add(possibles);
        }

        return new QuestionATrous(id, enonce, points, indice, explication, texte, reponses);
    }


//ILHAM
    private static QCM creerQCM(JsonObject json) {

    String id = json.get("id").getAsString();
    String enonce = json.get("enonce").getAsString();
    int points = json.get("points").getAsInt();

    String indice = "";
    if (json.has("indice")) {
        indice = json.get("indice").getAsString();
    }

    String explication = "";
    if (json.has("explication")) {
        explication = json.get("explication").getAsString();
    }

    List<String> propositions = new ArrayList<>();
    JsonArray tableauPropositions = json.getAsJsonArray("propositions");

    for (JsonElement element : tableauPropositions) {
        propositions.add(element.getAsString());
    }

    List<String> bonnesReponses = new ArrayList<>();
    JsonArray tableauReponses = json.getAsJsonArray("bonnesReponses");

    for (JsonElement element : tableauReponses) {
        bonnesReponses.add(element.getAsString());
    }

    return new QCM(id, enonce, indice, explication, points,
            propositions, bonnesReponses);
}

}