package fr.javalearning.controller;

import java.awt.event.*;
import java.util.*;

import fr.javalearning.model.*;
import fr.javalearning.view.QuestionATrousView;
import fr.javalearning.service.ScoreService;

// Réagit aux boutons de l'écran et compte les points
public class QuestionATrousController implements ActionListener {

    private Niveau niveau;
    private QuestionATrousView vue;
    private List<QuestionATrous> questions = new ArrayList<>();
    private QuestionATrous question;   // la question affichée

    private int numero = 0;
    private int essai = 1;
    private boolean indiceUtilise = false;
    private int score = 0;
    private int scoreMax = 0;

    private ScoreService scoreService = new ScoreService();
    private FinSerieListener finSerieListener;
    
    private ResultatListener resultatListener;

    public QuestionATrousController(Niveau niveau, QuestionATrousView vue) {
        this.niveau = niveau;
        this.vue = vue;

        // on garde seulement les textes à trous (pas les QCM)
        for (Question q : niveau.getQuestions()) {
            if (q instanceof QuestionATrous) {
                questions.add((QuestionATrous) q);
                scoreMax += q.getPoints();
            }
        }

        // les clics sur les boutons arrivent dans actionPerformed
        vue.addValiderListener(this);
        vue.addIndiceListener(this);
        vue.addSuivantListener(this);

        afficherQuestion();
    }

    // Appelée à chaque clic : on regarde le texte du bouton
    @Override
    public void actionPerformed(ActionEvent e) {
        String bouton = e.getActionCommand();

        if (bouton.equals("Valider")) {
            valider();
        } else if (bouton.equals("Indice")) {
            indice();
        } else if (bouton.equals("Suivant")) {
            suivant();
        }
    }

    private void afficherQuestion() {
        question = questions.get(numero);
        essai = 1;
        indiceUtilise = false;
        vue.afficherQuestion(question, niveau.getTitre(), numero + 1, questions.size());
        vue.afficherTentatives(2);
    }

    // Bouton Valider
    private void valider() {
        List<String> reponses = vue.getSaisies();

        for (String reponse : reponses) {
            if (reponse.isBlank()) {
                vue.afficherMessage("Remplis tous les trous !", QuestionATrousView.COULEUR_ERREUR);
                return;
            }
        }

        // un true ou false par trou
        boolean[] resultats = question.verifierChaqueTrou(reponses);

        if (question.verifierReponse(reponses)) {
            // bonne réponse
            int points = scoreService.calculerPoints(question, essai, indiceUtilise);
            score += points;
            notifierResultat(true, points);
            vue.afficherMessage("Bravo ! +" + points + " points", QuestionATrousView.COULEUR_SUCCES);
            finirQuestion(resultats);

        } else if (essai == 1) {
            // 1re erreur : on peut réessayer
            essai = 2;
            vue.marquerErreurs(resultats);
            vue.afficherTentatives(1);
            vue.afficherMessage("Corrige les cases en rouge.", QuestionATrousView.COULEUR_ERREUR);

        } else {
            // 2e erreur : on montre la solution
        	notifierResultat(false, 0);
            vue.afficherCorrection(question.getCorrection());
            finirQuestion(resultats);
        }
    }

    private void finirQuestion(boolean[] resultats) {
        vue.colorerChamps(resultats);
        vue.afficherExplication(question.getExplication());
        vue.passerEnModeCorrection();
    }

    // Bouton Indice
    private void indice() {
        indiceUtilise = true;
        vue.afficherIndice(question.getIndice());
        vue.desactiverIndice();
    }

    // Bouton Suivant
    private void suivant() {
        numero++;
        if (numero < questions.size()) {
            afficherQuestion();
        } else {
            finirNiveau();
        }
    }

    // Affiche le score et prévient la partie d'Alexandre
    private void finirNiveau() {
        ResultatExercice resultat = new ResultatExercice(niveau.getId(), "TROUS", score, scoreMax);
        vue.afficherFinNiveau(niveau.getTitre(), score, scoreMax, resultat.estReussi());
        if (finSerieListener != null) {
            finSerieListener.serieTerminee(resultat);
        }
    }

    public void setFinSerieListener(FinSerieListener listener) {
        finSerieListener = listener;
    }
    
    public void setResultatListener(ResultatListener listener) {
        resultatListener = listener;
    }

    private void notifierResultat(boolean reussie, int points) {
        if (resultatListener != null) {
            resultatListener.questionTerminee(question, reussie, points);
        }
    }

    public int getScore() {
        return score;
    }

    public int getScoreMax() {
        return scoreMax;
    }
}