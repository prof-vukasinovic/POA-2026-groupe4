package fr.javalearning.view;

import javax.swing.JFrame;

import fr.javalearning.controller.QuestionATrousController;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;

// Lance seulement ma partie, pour la tester
public class QuestionATrousPreview {

    public static void main(String[] args) {
        // on charge le niveau 1
        Niveau niveau = NiveauLoader.chargerNiveau("/niveaux/niveau1.json");

        // l'écran et le contrôleur
        QuestionATrousView vue = new QuestionATrousView();
        new QuestionATrousController(niveau, vue);

        // la fenêtre
        JFrame fenetre = new JFrame("Textes à trous");
        fenetre.setContentPane(vue);
        fenetre.setSize(850, 550);
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // le bouton Retour ferme la fenêtre
        vue.addRetourListener(e -> fenetre.dispose());

        fenetre.setVisible(true);
    }
}