package com.javalearning.view;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Font;

/** Page 01 de la maquette : point d'entree avant connexion. */
public class AccueilPanel extends JPanel {

    public AccueilPanel(MainFrame frame) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(80, 40, 40, 40));

        JLabel logo = new JLabel("JAVA LEARNING");
        logo.setFont(logo.getFont().deriveFont(Font.BOLD, 14f));
        logo.setAlignmentX(CENTER_ALIGNMENT);

        JLabel titre = new JLabel("Apprenez Java a votre rythme.");
        titre.setFont(titre.getFont().deriveFont(Font.BOLD, 30f));
        titre.setAlignmentX(CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Des exercices courts pour progresser, un niveau apres l'autre.");
        sousTitre.setAlignmentX(CENTER_ALIGNMENT);

        JButton connexion = new JButton("Se connecter");
        JButton inscription = new JButton("Creer un compte");
        for (JButton b : new JButton[] {connexion, inscription}) {
            b.setAlignmentX(CENTER_ALIGNMENT);
            b.setMaximumSize(new Dimension(220, 40));
        }
        connexion.addActionListener(e -> frame.showPage(Pages.CONNEXION));
        inscription.addActionListener(e -> frame.showPage(Pages.INSCRIPTION));

        add(logo);
        add(Box.createVerticalStrut(20));
        add(titre);
        add(Box.createVerticalStrut(10));
        add(sousTitre);
        add(Box.createVerticalStrut(40));
        add(connexion);
        add(Box.createVerticalStrut(12));
        add(inscription);
    }
}
