package com.javalearning.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

/** Page 03 de la maquette : tableau de bord + acces parcours / profil / classement. */
public class MenuPrincipalPanel extends JPanel {

    public MenuPrincipalPanel(MainFrame frame) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        // Menu lateral
        JPanel lateral = new JPanel(new GridLayout(0, 1, 0, 8));
        lateral.add(bouton("Accueil", frame, Pages.MENU));
        lateral.add(bouton("Parcours", frame, Pages.PARCOURS));
        lateral.add(bouton("Classement", frame, Pages.CLASSEMENT));
        lateral.add(bouton("Mon profil", frame, Pages.PROFIL));
        lateral.add(bouton("Deconnexion", frame, Pages.ACCUEIL));
        add(lateral, BorderLayout.WEST);

        // Centre : bonjour + stats (valeurs factices tant que le module Alexandre n'est pas branche)
        JPanel centre = new JPanel(new GridLayout(0, 1, 0, 12));
        JLabel bonjour = new JLabel("Bonjour ! Pret a continuer ?");
        bonjour.setFont(bonjour.getFont().deriveFont(Font.BOLD, 24f));
        centre.add(bonjour);
        centre.add(new JLabel("Score total : 0 pts   |   Niveaux reussis : 0/6   |   Progression : 0 %"));
        JButton continuer = new JButton("Continuer a apprendre");
        continuer.addActionListener(e -> frame.showPage(Pages.PARCOURS));
        centre.add(continuer);
        add(centre, BorderLayout.CENTER);
    }

    private JButton bouton(String texte, MainFrame frame, String page) {
        JButton b = new JButton(texte);
        b.addActionListener(e -> frame.showPage(page));
        return b;
    }
}
