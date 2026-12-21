
package fr.javalearning.model;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class QCM extends Question {

    private List<String> propositions;
    private List<String> bonnesReponses;

    public QCM(String id, String enonce, String indice,
               String explication, int points,
               List<String> propositions,
               List<String> bonnesReponses) {

        super(id, enonce, indice, explication, points);

        this.propositions = propositions;
        this.bonnesReponses = bonnesReponses;
    }

    public List<String> getPropositions() {
        return propositions;
    }

    public List<String> getBonnesReponses() {
        return bonnesReponses;
    }

    @Override
    public boolean verifierReponse(List<String> reponses) {

        if (reponses == null) {
            return false;
        }

        Set<String> reponsesUtilisateur = new HashSet<>(reponses);
        Set<String> reponsesCorrectes = new HashSet<>(bonnesReponses);

        return reponsesUtilisateur.equals(reponsesCorrectes);
    }
}
