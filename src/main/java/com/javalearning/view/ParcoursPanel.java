package com.javalearning.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/** Page 04 de la maquette : les 6 niveaux, seul le premier est debloque au depart. */
public class ParcoursPanel extends JPanel {

    private static final String[] NIVEAUX = {
        "Variables et types de donnees",
        "Conditions et operateurs",
        "Boucles",
        "Tableaux",
        "Methodes",
        "Classes, objets et heritage"
    };

    public ParcoursPanel(MainFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(new JLabel("Votre parcours"), BorderLayout.NORTH);

        JPanel liste = new JPanel(new GridLayout(0, 1, 0, 8));
        for (int i = 0; i < NIVEAUX.length; i++) {
            boolean debloque = (i == 0); // TODO : demander a ProgressionService (Alexandre)
            JButton b = new JButton(String.format("%02d  %s  -  %s", i + 1, NIVEAUX[i],
                    debloque ? "Disponible" : "Verrouille"));
            b.setEnabled(debloque);
            b.addActionListener(e -> frame.showPage(Pages.CHOIX_ACTIVITE));
            liste.add(b);
        }
        add(liste, BorderLayout.CENTER);

        JButton retour = new JButton("Retour au menu");
        retour.addActionListener(e -> frame.showPage(Pages.MENU));
        add(retour, BorderLayout.SOUTH);
    }
}
