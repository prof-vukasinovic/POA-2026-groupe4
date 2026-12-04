package fr.javalearning.model;

import java.util.ArrayList;
import java.util.List;

// Une question à trou
public
class QuestionATrous extends Question {

    public static final String A_REMPLIR = "___";

    private String texte;
    private List<List<String>> bonnesReponses;

    public QuestionATrous(String id, String enonce, int points, String indice,
                          String explication, String texte,
                          List<List<String>> bonnesReponses) {

        super(id, enonce, indice, explication, points);

        this.texte = texte;
        this.bonnesReponses = bonnesReponses;

        if (getNbTrous() != bonnesReponses.size()) {
            throw new IllegalArgumentException("Question " + id
                    + " : le nombre de réponses ne correspond pas au nombre de trous");
        }
    }

    public String getType() {
        return "TROUS";
    }

    // Découpe le texte en morceaux
    public List<String> getMorceaux() {
        return List.of(texte.split(A_REMPLIR, -1));
    }

    // Retourne le nombre de trous
    public int getNbTrous() {
        return getMorceaux().size() - 1;
    }

    // Vérifie une réponse
    public boolean verifierTrou(int numero, String saisie) {

        if (saisie == null || saisie.trim().isEmpty()) {
            return false;
        }

        saisie = nettoyer(saisie);

        for (String reponse : bonnesReponses.get(numero)) {
            if (nettoyer(reponse).equals(saisie)) {
                return true;
            }
        }

        return false;
    }

    // Vérifie chaque trou
    public boolean[] verifierChaqueTrou(List<String> saisies) {

        boolean[] resultats = new boolean[getNbTrous()];

        for (int i = 0; i < resultats.length; i++) {
            if (i < saisies.size()) {
                resultats[i] = verifierTrou(i, saisies.get(i));
            } else {
                resultats[i] = false;
            }
        }

        return resultats;
    }

    // Vérifie si toute la question est correcte
    @Override
    public boolean verifierReponse(List<String> reponses) {

        if (reponses == null || reponses.size() != getNbTrous()) {
            return false;
        }

        for (boolean resultat : verifierChaqueTrou(reponses)) {
            if (!resultat) {
                return false;
            }
        }

        return true;
    }

    // Retourne les bonnes réponses
    public List<String> getCorrection() {

        List<String> correction = new ArrayList<>();

        for (List<String> reponses : bonnesReponses) {
            correction.add(reponses.get(0));
        }

        return correction;
    }

    public String getTexte() {
        return texte;
    }

    // Nettoie les espaces
    private String nettoyer(String s) {
        return s.trim().replaceAll("\\s+", " ");
    }
}
