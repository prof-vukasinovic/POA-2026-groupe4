package com.javalearning.view;

import fr.javalearning.controller.QCMController;
import fr.javalearning.controller.QuestionATrousController;
import fr.javalearning.model.Niveau;
import fr.javalearning.view.QCMView;
import fr.javalearning.view.QuestionATrousView;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;

/** Fenetre unique de l'application : les pages sont des JPanel dans un CardLayout. */
public class MainFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel container = new JPanel(cardLayout);

    public MainFrame() {
        super("Java Learning");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        // Pages de Taha
        addPage(Pages.ACCUEIL, new AccueilPanel(this));
        addPage(Pages.MENU, new MenuPrincipalPanel(this));
        addPage(Pages.PARCOURS, new ParcoursPanel(this));
        addPage(Pages.CLASSEMENT, new ClassementPanel(this));

        // Pages des autres : placeholders a remplacer lors de l'integration
        addPage(Pages.CONNEXION, new PlaceholderPanel(this, "Connexion (Alexandre)", Pages.MENU));
        addPage(Pages.INSCRIPTION, new PlaceholderPanel(this, "Inscription (Alexandre)", Pages.MENU));
        addPage(Pages.PROFIL, new PlaceholderPanel(this, "Profil (Alexandre)", Pages.MENU));
        addPage(Pages.CHOIX_ACTIVITE, new PlaceholderPanel(this, "Choix QCM / Textes a trous (Taha, taches 6-7)", Pages.PARCOURS));
        addPage(Pages.QCM, new PlaceholderPanel(this, "QCM (Ilham)", Pages.PARCOURS));
        addPage(Pages.TROUS, new PlaceholderPanel(this, "Textes a trous (Rama)", Pages.PARCOURS));

        setContentPane(container);
        pack();
        showPage(Pages.ACCUEIL);
    }

    public void addPage(String name, JPanel panel) {
        container.add(panel, name);
    }

    /** Navigation : appelee par tous les boutons. */
    public void showPage(String name) {
        cardLayout.show(container, name);
    }



    // Ouvre les QCM d'un niveau ; retourne le contrôleur pour brancher les écouteurs
    public QCMController ouvrirQCM(Niveau niveau) {
        QCMView vue = new QCMView();
        QCMController controleur = new QCMController(niveau, vue);
        vue.getBoutonRetour().addActionListener(e -> showPage(Pages.PARCOURS));
        addPage(Pages.QCM, vue);
        showPage(Pages.QCM);
        return controleur;
    }

    // Ouvre les textes à trous d'un niveau
    public void ouvrirTextesATrous(Niveau niveau) {
        QuestionATrousView vue = new QuestionATrousView();
        new QuestionATrousController(niveau, vue);
        vue.addRetourListener(e -> showPage(Pages.PARCOURS));
        addPage(Pages.TROUS, vue);
        showPage(Pages.TROUS);
    }
}
