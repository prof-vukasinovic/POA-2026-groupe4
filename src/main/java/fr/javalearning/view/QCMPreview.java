package fr.javalearning.view;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import fr.javalearning.controller.QCMController;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;

/** Lance la partie QCM seule : choix du niveau, puis la série de questions. */
public class QCMPreview {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QCMPreview::choisirNiveau);
    }

    private static void choisirNiveau() {
        Object[] niveaux = NiveauLoader.chargerTous().toArray();

        if (niveaux.length == 0) {
            System.out.println("Aucun niveau trouvé.");
            return;
        }

        Niveau niveau = (Niveau) JOptionPane.showInputDialog(
                null, "Choisis un niveau :", "Exercices QCM",
                JOptionPane.QUESTION_MESSAGE, null, niveaux, niveaux[0]);

        if (niveau == null) { // l'utilisateur a annulé
            return;
        }

        QCMView view = new QCMView();
        new QCMController(niveau, view);

        JFrame fenetre = new JFrame("Java Learning - Partie QCM");
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fenetre.setContentPane(view);
        fenetre.setSize(850, 650);
        fenetre.setMinimumSize(new java.awt.Dimension(700, 450));
        fenetre.setLocationRelativeTo(null);

        // Retour : ferme la série et revient au choix du niveau
        view.getBoutonRetour().addActionListener(e -> {
            fenetre.dispose();
            choisirNiveau();
        });

        fenetre.setVisible(true);
    }
}