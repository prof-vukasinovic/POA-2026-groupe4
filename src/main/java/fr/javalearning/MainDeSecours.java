package fr.javalearning;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fr.javalearning.view.AccueilDeSecoursPanel;
import fr.javalearning.view.QCMPreview;
import fr.javalearning.view.QuestionATrousPreview;
import fr.javalearning.view.UtilisateurPreview;

/**
 * Main principal de secours pour l'application : affiche la page d'accueil avec ses 3 boutons, avec une preview par bouton
 */
public class MainDeSecours {
	/**
	 * Lance l'appli
	 * 
	 * @param args arguments de la ligne de commande (pas utile)
	 */
	public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AccueilDeSecoursPanel accueil = new AccueilDeSecoursPanel();

            accueil.ajouterQcmListener(e -> QCMPreview.main(new String[0]));
            accueil.ajouterTrousListener(e -> QuestionATrousPreview.main(new String[0]));
            accueil.ajouterComptesListener(e -> UtilisateurPreview.main(new String[0]));

            JFrame fenetre = new JFrame("Java Learning");
            fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fermer l'accueil quitte l'application
            fenetre.setContentPane(accueil);
            fenetre.setSize(850, 550);
            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        });
    }
}
