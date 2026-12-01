package fr.javalearning.model;

import java.util.List;

public abstract class Question {

    protected String id;
    protected String enonce;
    protected String indice;
    protected String explication;
    protected int points;

    public Question(String id, String enonce, String indice,
                    String explication, int points) {
        this.id = id;
        this.enonce = enonce;
        this.indice = indice;
        this.explication = explication;
        this.points = points;
    }

    public String getId() {
        return id;
    }

    public String getEnonce() {
        return enonce;
    }

    public String getIndice() {
        return indice;
    }

    public String getExplication() {
        return explication;
    }

    public int getPoints() {
        return points;
    }

    public abstract boolean verifierReponse(List<String> reponses);
}
