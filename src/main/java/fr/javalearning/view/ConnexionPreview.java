package fr.javalearning.view;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Affiche la page de connexion, pour la tester
 */
public class ConnexionPreview {
	public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ConnexionView vue = new ConnexionView();

            vue.ajouterConnexionListener(e -> {
                if (vue.getPseudo().isBlank() || vue.getMotDePasse().isBlank()) {
                    vue.afficherErreur("Veuillez remplir tous les champs.");
                } else {
                    vue.effacerErreur();
                    System.out.println("Connexion demandée pour : " + vue.getPseudo());
                }
            });
            vue.ajouterInscriptionListener(e -> System.out.println("Vers l'inscription"));

            JFrame fenetre = new JFrame("Java Learning - Page de connexion");
            fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            fenetre.setContentPane(vue);
            fenetre.setSize(850, 550);
            fenetre.setMinimumSize(new java.awt.Dimension(700, 450));
            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        });
    }
}
