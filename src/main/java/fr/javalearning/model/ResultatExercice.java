package fr.javalearning.model;

// Le résultat d'une série d'exercices (pour la progression d'Alexandre)
// type : "TROUS" ou "QCM"
public record ResultatExercice(String idNiveau, String type, int score, int scoreMax) {

    // il faut au moins 60 % pour réussir
    public static final int SEUIL_REUSSITE = 60;

    public boolean estReussi() {
        if (scoreMax == 0) {
            return false;
        }
        return score * 100 / scoreMax >= SEUIL_REUSSITE;
    }
}