package fr.javalearning.view;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Affiche la page d'inscription, pour la tester
 */
public class InscriptionPreview {
	public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InscriptionView vue = new InscriptionView();

            vue.ajouterInscriptionListener(e -> {
                if (vue.getPseudo().isBlank() || vue.getMotDePasse().isBlank()) {
                    vue.afficherErreur("Veuillez remplir tous les champs.");
                } else if (!vue.getMotDePasse().equals(vue.getConfirmation())) {
                    vue.afficherErreur("Les mots de passe ne correspondent pas.");
                } else {
                    vue.effacerErreur();
                    System.out.println("Inscription demandée pour : " + vue.getPseudo());
                }
            });
            vue.ajouterRetourListener(e -> System.out.println("Retour"));

            JFrame fenetre = new JFrame("Java Learning - Page d'inscription");
            fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            fenetre.setContentPane(vue);
            fenetre.setSize(850, 600);
            fenetre.setMinimumSize(new java.awt.Dimension(700, 500));
            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        });
    }
}
