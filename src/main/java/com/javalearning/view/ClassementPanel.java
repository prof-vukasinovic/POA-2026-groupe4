package com.javalearning.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.util.Comparator;
import java.util.List;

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

        // Donnees factices pour tester l'affichage
        rafraichir(List.of(new Entree("Lucas", 6, 540), new Entree("Thomas", 1, 85),
                new Entree("Emma", 5, 425)));
    }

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
