package fr.javalearning.view;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fr.javalearning.controller.QCMController;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;


public class QCMPreview {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Niveau niveau = NiveauLoader.chargerNiveau("/niveaux/niveau1.json");

            if (niveau == null) {
                System.out.println("Impossible de charger le niveau.");
                return;
            }

            QCMView view = new QCMView();

            new QCMController(niveau, view);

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