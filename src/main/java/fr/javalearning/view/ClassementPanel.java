package fr.javalearning.view;

import java.awt.BorderLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Comparator;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import fr.javalearning.model.JsonUtilisateurRepository;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;
import fr.javalearning.model.Question;
import fr.javalearning.model.ResultatExercice;
import fr.javalearning.model.Utilisateur;

/** Page 09 de la maquette : classement local trie par score decroissant. */
public class ClassementPanel extends JPanel {

    /** Ligne du classement. A terme, alimentee par le stockage d'Alexandre. */
    public record Entree(String pseudo, int niveaux, int score) { }

    private final DefaultTableModel modele =
            new DefaultTableModel(new Object[] {"Rang", "Utilisateur", "Niveaux", "Score"}, 0);

    public ClassementPanel(MainFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JTable table = new JTable(modele);
        table.setEnabled(false);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton retour = new JButton("Retour au menu");
        retour.addActionListener(e -> frame.showPage(Pages.MENU));
        add(retour, BorderLayout.SOUTH);

    
         // [Ilham] 
        // On relit les comptes a chaque affichage, pour avoir les scores a jour
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                chargerJoueurs();
            }
        });
        // [Ilham] FIN
    }

    // [Ilham]  nouvelles methodes (vrais joueurs et niveaux reussis)
    private void chargerJoueurs() {
        List<Utilisateur> joueurs =
                new JsonUtilisateurRepository(JsonUtilisateurRepository.cheminParDefaut()).charger();
        rafraichir(creerEntrees(joueurs, NiveauLoader.chargerTous()));
    }

    static List<Entree> creerEntrees(List<Utilisateur> joueurs, List<Niveau> niveaux) {
        return joueurs.stream()
                .map(u -> new Entree(u.getPseudo(), compterNiveauxReussis(u, niveaux), u.getScoreTotal()))
                .toList();
    }

    // Meme regle que ProgressionService : au moins 60 % des questions du niveau
    private static int compterNiveauxReussis(Utilisateur joueur, List<Niveau> niveaux) {
        int reussis = 0;
        for (Niveau niveau : niveaux) {
            long questions = niveau.getQuestions().stream()
                    .map(Question::getId)
                    .filter(joueur::aReussi)
                    .count();
            if (niveau.getNbQuestions() > 0
                    && questions * 100 / niveau.getNbQuestions() >= ResultatExercice.SEUIL_REUSSITE) {
                reussis++;
            }
        }
        return reussis;
    }

    // [Ilham] FIN


    /** Trie par score decroissant et remplit le tableau. */
    public void rafraichir(List<Entree> entrees) {
        modele.setRowCount(0);
        List<Entree> tri = entrees.stream()
                .sorted(Comparator.comparingInt(Entree::score).reversed())
                .toList();
        for (int i = 0; i < tri.size(); i++) {
            Entree e = tri.get(i);
            modele.addRow(new Object[] {i + 1, e.pseudo(), e.niveaux() + "/6", e.score() + " pts"});
        }
    }
}
