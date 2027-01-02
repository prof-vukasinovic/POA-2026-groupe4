package fr.javalearning.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Page d'accueil de secours, avec 3 boutons : chacun ouvre une partie de l'application
 */
public class AccueilDeSecoursPanel extends JPanel{
	private static final long serialVersionUID = 1L;

    private static final Color BLEU = new Color(45, 91, 150);
    private static final Color FOND = new Color(243, 246, 251);
    private static final Color GRIS = new Color(100, 110, 125);
    private static final Color BORDURE = new Color(225, 231, 240);

    private final JButton boutonQcm;
    private final JButton boutonTrous;
    private final JButton boutonComptes;
    
    /**
     * Constructeur de la page
     */
    public AccueilDeSecoursPanel() {
        setLayout(new GridBagLayout()); 
        setBackground(FOND);

        JPanel carte = new JPanel();
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
        carte.setBackground(Color.WHITE);
        carte.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDURE, 1, true),
                new EmptyBorder(30, 40, 30, 40)));

        JLabel titre = new JLabel("Java Learning");
        titre.setFont(new Font("Arial", Font.BOLD, 28));
        titre.setForeground(BLEU);
        titre.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sousTitre = new JLabel("Choisis une partie à ouvrir");
        sousTitre.setFont(new Font("Arial", Font.PLAIN, 15));
        sousTitre.setForeground(GRIS);
        sousTitre.setAlignmentX(Component.LEFT_ALIGNMENT);

        boutonQcm = creerBouton("Exercices QCM");
        boutonTrous = creerBouton("Textes à trous");
        boutonComptes = creerBouton("Comptes utilisateurs");

        carte.add(Box.createHorizontalStrut(340)); 
        carte.add(titre);
        carte.add(Box.createVerticalStrut(6));
        carte.add(sousTitre);
        carte.add(Box.createVerticalStrut(26));
        carte.add(boutonQcm);
        carte.add(Box.createVerticalStrut(12));
        carte.add(boutonTrous);
        carte.add(Box.createVerticalStrut(12));
        carte.add(boutonComptes);

        add(carte);
    }
    
    private JButton creerBouton(String texte) {
        JButton bouton = new JButton(texte);
        bouton.setFont(new Font("Arial", Font.BOLD, 14));
        bouton.setBackground(BLEU);
        bouton.setForeground(Color.WHITE);
        bouton.setFocusPainted(false);
        bouton.setBorder(new EmptyBorder(14, 20, 14, 20));
        bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bouton.setOpaque(true);
        bouton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        bouton.setAlignmentX(Component.LEFT_ALIGNMENT);
        return bouton;
    }
    
    /**
     * Connecte sur le bouton des QCMs
     *
     * @param listener action à faire qd on appuie dessus
     */
    public void ajouterQcmListener(ActionListener listener) {
        boutonQcm.addActionListener(listener);
    }

    /**
     * Branche une action sur le bouton des txts à trou
     *
     * @param listener action à faire qd on appuie dessus
     */
    public void ajouterTrousListener(ActionListener listener) {
        boutonTrous.addActionListener(listener);
    }

    /**
     * Branche une action sur le bouton de gestion des comptes
     *
     * @param listener action à faire qd on appuie dessus
     */
    public void ajouterComptesListener(ActionListener listener) {
        boutonComptes.addActionListener(listener);
    }
}
