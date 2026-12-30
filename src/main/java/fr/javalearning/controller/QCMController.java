
package fr.javalearning.controller;

import fr.javalearning.model.Niveau;
import fr.javalearning.model.QCM;
import fr.javalearning.model.Question;
import fr.javalearning.model.ResultatExercice;
import fr.javalearning.service.ScoreService;
import fr.javalearning.view.QCMView;

import java.util.ArrayList;
import java.util.List;

public class QCMController {

    private List<QCM> questions;
    private QCMView view;
    private int index;

    private List<List<String>> reponsesSauvegardees;
    private List<Integer> tentatives;
    private List<Boolean> questionsCorrigees;
    private List<Boolean> questionsReussies;
    private List<Boolean> indicesUtilises;

    private ScoreService scoreService;
    private int score;
    
    private ResultatListener resultatListener;
    private FinSerieListener finSerieListener;
    private String idNiveau = "";
    private boolean serieNotifiee = false;

    public QCMController(Niveau niveau, QCMView view) {
        this(filtrerQCM(niveau), view);
        this.idNiveau = niveau.getId();
        view.afficherNiveau(niveau.getTitre());
    }

    // On garde seulement les QCM du niveau (pas les textes a trous)
    private static List<QCM> filtrerQCM(Niveau niveau) {
        List<QCM> qcms = new ArrayList<>();
        for (Question question : niveau.getQuestions()) {
            if (question instanceof QCM) {
                qcms.add((QCM) question);
            }
        }
        return qcms;
    }

    public QCMController(List<QCM> questions, QCMView view) {

        this.questions = questions;
        this.view = view;
        this.index = 0;
        this.score = 0;
        this.scoreService = new ScoreService();

        reponsesSauvegardees = new ArrayList<>();
        tentatives = new ArrayList<>();
        questionsCorrigees = new ArrayList<>();
        questionsReussies = new ArrayList<>();
        indicesUtilises = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            reponsesSauvegardees.add(new ArrayList<>());
            tentatives.add(0);
            questionsCorrigees.add(false);
            questionsReussies.add(false);
            indicesUtilises.add(false);
        }

        view.getBoutonValider().addActionListener(e -> verifierReponse());
        view.getBoutonIndice().addActionListener(e -> afficherIndice());
        view.getBoutonPrecedent().addActionListener(e -> questionPrecedente());
        view.getBoutonSuivant().addActionListener(e -> questionSuivante());
        view.getBoutonTerminer().addActionListener(e -> terminerSerie());

        if (questions.isEmpty()) {
            view.afficherAucunQCM();
        } else {
            afficherQuestionActuelle();
        }
    }

    private void afficherQuestionActuelle() {

        QCM qcm = questions.get(index);

        view.afficherQuestion(
                qcm,
                index + 1,
                questions.size(),
                reponsesSauvegardees.get(index),
                questionsCorrigees.get(index),
                questionsReussies.get(index)
        );

        if (!questionsCorrigees.get(index)
                && tentatives.get(index) > 0) {

            view.afficherTentativeIncorrecte(
                    qcm,
                    reponsesSauvegardees.get(index)
            );
        }

        view.afficherScore(score, calculerScoreMax());

        view.afficherProgression(
                calculerQuestionsTerminees(),
                questions.size()
        );

        view.activerNavigation(
                index > 0,
                index < questions.size() - 1
        );

        activerFinSiComplet();
    }

    private void activerFinSiComplet() {
        view.activerFin(calculerQuestionsTerminees() == questions.size());
    }

    private void terminerSerie() {
        ResultatExercice resultat = new ResultatExercice(
                idNiveau, "QCM", score, calculerScoreMax()
        );

        view.afficherFinSerie(score, resultat.scoreMax(), resultat.estReussi(),
                questionsReussies, this::revoirQuestion, this::recommencer);

        // on ne prévient qu'une fois, même si on revient sur le bilan
        if (finSerieListener != null && !serieNotifiee) {
            serieNotifiee = true;
            finSerieListener.serieTerminee(resultat);
        }
    }

    private void revoirQuestion(int numero) {
        index = numero;
        afficherQuestionActuelle();
    }

    private void recommencer() {
        for (int i = 0; i < questions.size(); i++) {
            reponsesSauvegardees.set(i, new ArrayList<>());
            tentatives.set(i, 0);
            questionsCorrigees.set(i, false);
            questionsReussies.set(i, false);
            indicesUtilises.set(i, false);
        }
        index = 0;
        score = 0;
        serieNotifiee = false;
        afficherQuestionActuelle();
    }

    public void setFinSerieListener(FinSerieListener listener) {
        this.finSerieListener = listener;
    }

    private int calculerQuestionsTerminees() {

        int terminees = 0;

        for (boolean corrigee : questionsCorrigees) {
            if (corrigee) {
                terminees++;
            }
        }

        return terminees;
    }

    private void verifierReponse() {

        List<String> reponses = view.getReponsesSelectionnees();

        if (reponses.isEmpty()) {
            view.afficherResultat(
                    "Sélectionne au moins une réponse.",
                    false
            );
            return;
        }

        if (questionsCorrigees.get(index)) {
            return;
        }

        reponsesSauvegardees.set(index, new ArrayList<>(reponses));
        tentatives.set(index, tentatives.get(index) + 1);

        QCM qcm = questions.get(index);

        if (qcm.verifierReponse(reponses)) {

            questionsCorrigees.set(index, true);
            questionsReussies.set(index, true);

            int points = scoreService.calculerPoints(
                    qcm,
                    tentatives.get(index),
                    indicesUtilises.get(index)
            );
            score += points;
            notifierResultat(qcm, true, points);

            afficherQuestionActuelle();

        } else if (tentatives.get(index) < 2) {

            view.afficherTentativeIncorrecte(qcm, reponses);

        } else {

            questionsCorrigees.set(index, true);
            questionsReussies.set(index, false);
            
            notifierResultat(qcm, false, 0);

            view.afficherCorrectionFinale(qcm);

            view.afficherScore(score, calculerScoreMax());

            view.afficherProgression(
                    calculerQuestionsTerminees(),
                    questions.size()
            );
            activerFinSiComplet();
        }
    }

    private int calculerScoreMax() {

        int total = 0;

        for (QCM qcm : questions) {
            total += qcm.getPoints();
        }

        return total;
    }

    private void afficherIndice() {

        if (questionsCorrigees.get(index)) {
            return;
        }

        QCM qcm = questions.get(index);

        if (qcm.getIndice() != null && !qcm.getIndice().isEmpty()) {

            indicesUtilises.set(index, true);
            view.afficherIndice(qcm.getIndice());

        } else {
            view.afficherIndice("Aucun indice disponible.");
        }
    }

    private void questionSuivante() {

        if (index < questions.size() - 1) {

            reponsesSauvegardees.set(
                    index,
                    new ArrayList<>(view.getReponsesSelectionnees())
            );

            index++;
            afficherQuestionActuelle();
        }
    }

    private void questionPrecedente() {

        if (index > 0) {

            reponsesSauvegardees.set(
                    index,
                    new ArrayList<>(view.getReponsesSelectionnees())
            );

            index--;
            afficherQuestionActuelle();
        }
    }
    
    public void setResultatListener(ResultatListener listener) {
        this.resultatListener = listener;
    }

    private void notifierResultat(QCM qcm, boolean reussie, int points) {
        if (resultatListener != null) {
            resultatListener.questionTerminee(qcm, reussie, points);
        }
    }

    public int getScore() {
        return score;
    }
}
