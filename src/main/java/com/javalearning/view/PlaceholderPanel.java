package com.javalearning.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

/** Page temporaire pour les modules pas encore integres. */
public class PlaceholderPanel extends JPanel {
    public PlaceholderPanel(MainFrame frame, String titre, String pageRetour) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        add(new JLabel("A venir : " + titre, SwingConstants.CENTER), BorderLayout.CENTER);
        JButton retour = new JButton("Retour");
        retour.addActionListener(e -> frame.showPage(pageRetour));
        add(retour, BorderLayout.SOUTH);
    }
}
