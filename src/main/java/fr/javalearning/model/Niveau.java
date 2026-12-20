package fr.javalearning.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Un niveau : un id, un titre et une liste de questions
public class Niveau {

    private String id;
    private String titre;
    private List<Question> questions = new ArrayList<>();

    public Niveau(String id, String titre) {
        this.id = id;
        this.titre = titre;
    }

    // Ajoute une question au niveau
    public void ajouterQuestion(Question question) {
        questions.add(question);
    }

    // Retourne les questions (on ne peut pas les modifier de l'extérieur)
    public List<Question> getQuestions() {
        return Collections.unmodifiableList(questions);
    }

    // Retourne la question numéro index (commence à 0)
    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getNbQuestions() {
        return questions.size();
    }

    // Score max = somme des points de toutes les questions
    public int getScoreMax() {
        int total = 0;
        for (Question q : questions) {
            total += q.getPoints();
        }
        return total;
    }

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    @Override
    public String toString() {
        return titre + " (" + getNbQuestions() + " questions)";
    }
}