
package fr.javalearning.view;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fr.javalearning.controller.QCMController;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;
import fr.javalearning.model.QCM;
import fr.javalearning.model.Question;

import java.util.ArrayList;
import java.util.List;

public class QCMPreview {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Niveau niveau = NiveauLoader.chargerNiveau("/niveaux/niveau1.json");

            if (niveau == null) {
                System.out.println("Impossible de charger le niveau.");
                return;
            }

            List<QCM> questionsQCM = new ArrayList<>();

            for (Question question : niveau.getQuestions()) {

                if (question instanceof QCM) {
                    questionsQCM.add((QCM) question);
                }
            }

            if (questionsQCM.isEmpty()) {
                System.out.println("Aucun QCM trouvé.");
                return;
            }

            QCMView view = new QCMView();

            new QCMController(questionsQCM, view);

            JFrame fenetre = new JFrame("Java Learning - Partie QCM");

            fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            fenetre.setContentPane(view);
            fenetre.setSize(850, 550);
            fenetre.setMinimumSize(new java.awt.Dimension(700, 450));
            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        });
    }
}
