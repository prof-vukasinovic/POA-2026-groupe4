package fr.javalearning.controller;

import fr.javalearning.model.QCM;
import fr.javalearning.view.QCMView;

import java.util.List;

public class QCMController {

    private QCM qcm;
    private QCMView view;
    private int tentatives;

    public QCMController(QCM qcm, QCMView view) {

        this.qcm = qcm;
        this.view = view;
        this.tentatives = 0;

        view.afficherQuestion(qcm);

        view.getBoutonValider().addActionListener(e -> verifierReponse());

        view.getBoutonIndice().addActionListener(e -> {
            if (qcm.getIndice() != null && !qcm.getIndice().isEmpty()) {
                view.afficherIndice(qcm.getIndice());
            }
        });
    }

    private void verifierReponse() {

        List<String> reponses = view.getReponsesSelectionnees();

        tentatives++;

        if (qcm.verifierReponse(reponses)) {

            view.afficherResultat("Bonne réponse !");
            view.afficherExplication(qcm.getExplication());
            view.getBoutonValider().setEnabled(false);

        } else if (tentatives < 2) {

            view.afficherResultat("Mauvaise réponse. Essaie encore !");

        } else {

            view.afficherResultat("Tu as épuisé tes tentatives.");
            view.afficherExplication(qcm.getExplication());
            view.getBoutonValider().setEnabled(false);
        }
    }
}