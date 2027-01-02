package fr.javalearning.view;

import java.util.Arrays;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import fr.javalearning.controller.QCMController;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;
import fr.javalearning.model.QCM;

/** Lance la partie QCM seule : choix du niveau, puis la série de questions. */
public class QCMPreview {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QCMPreview::choisirNiveau);
    }

    private static void choisirNiveau() {
        List<Niveau> niveaux = NiveauLoader.chargerTous();

        if (niveaux.isEmpty()) {
            System.out.println("Aucun niveau trouvé.");
            return;
        }

        // Libellés avec le nombre de QCM seulement (pas les textes à trous)
        String[] libelles = new String[niveaux.size()];
        for (int i = 0; i < libelles.length; i++) {
            Niveau n = niveaux.get(i);
            libelles[i] = n.getTitre();
        }

        Object choix = JOptionPane.showInputDialog(
                null, "Choisis un niveau :", "Exercices QCM",
                JOptionPane.QUESTION_MESSAGE, null, libelles, libelles[0]);

        if (choix == null) { // l'utilisateur a annulé
            return;
        }

        Niveau niveau = niveaux.get(Arrays.asList(libelles).indexOf(choix));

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