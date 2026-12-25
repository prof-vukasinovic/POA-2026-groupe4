
package fr.javalearning.view;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import fr.javalearning.model.QuestionATrous;

// Écran des textes à trous (seulement l'affichage)
public class QuestionATrousView extends JPanel {

    public static final Color COULEUR_ERREUR = new Color(200, 0, 0);
    public static final Color COULEUR_SUCCES = new Color(0, 140, 0);
    public static final Color COULEUR_INFO = new Color(0, 0, 160);

    private static final Color VERT = new Color(200, 255, 200);
    private static final Color ROUGE = new Color(255, 200, 200);

    private static final Font POLICE_CODE =
            new Font("Monospaced", Font.PLAIN, 16);

    private JLabel titreLabel = new JLabel();
    private JProgressBar progression = new JProgressBar();
    private JLabel tentativesLabel = new JLabel(" ");
    private JLabel enonceLabel = new JLabel();

    private JPanel zoneCode = new JPanel();

    private JLabel messageLabel = new JLabel(" ");

    // JTextArea pour afficher les explications sur plusieurs lignes
    private JTextArea explicationLabel = new JTextArea();

    private JButton boutonRetour = new JButton("Retour au parcours");
    private JButton boutonIndice = new JButton("Indice");
    private JButton boutonValider = new JButton("Valider");
    private JButton boutonSuivant = new JButton("Suivant");

    // Une case par trou
    private List<JTextField> zonesSaisie = new ArrayList<>();

    public QuestionATrousView() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // En haut : titre, progression, essais, énoncé
        JPanel haut = new JPanel();
        haut.setLayout(new BoxLayout(haut, BoxLayout.Y_AXIS));

        titreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        enonceLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        progression.setAlignmentX(LEFT_ALIGNMENT);

        haut.add(titreLabel);
        haut.add(progression);
        haut.add(tentativesLabel);
        haut.add(enonceLabel);

        add(haut, BorderLayout.NORTH);

        // Au milieu : le code avec les trous
        zoneCode.setLayout(new BoxLayout(zoneCode, BoxLayout.Y_AXIS));
        zoneCode.setBackground(Color.WHITE);
        zoneCode.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        add(zoneCode, BorderLayout.CENTER);

        // En bas : message, explication, boutons
        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        boutons.add(boutonRetour);
        boutons.add(boutonIndice);
        boutons.add(boutonValider);
        boutons.add(boutonSuivant);

        // Configuration des explications
        explicationLabel.setEditable(false);
        explicationLabel.setLineWrap(true);
        explicationLabel.setWrapStyleWord(true);
        explicationLabel.setBackground(getBackground());

        JPanel bas = new JPanel(new BorderLayout());

        bas.add(messageLabel, BorderLayout.NORTH);
        bas.add(explicationLabel, BorderLayout.CENTER);
        bas.add(boutons, BorderLayout.SOUTH);

        add(bas, BorderLayout.SOUTH);
    }

    // Affiche une nouvelle question
    public void afficherQuestion(
            QuestionATrous question,
            String titreNiveau,
            int numero,
            int total) {

        titreLabel.setText(
                titreNiveau + " - Question " + numero + "/" + total
        );

        progression.setMaximum(total);
        progression.setValue(numero);

        enonceLabel.setText(question.getEnonce());

        // On enlève l'ancienne question
        zoneCode.removeAll();
        zonesSaisie.clear();

        List<String> morceaux = question.getMorceaux();

        JPanel ligne = nouvelleLigne();

        for (int i = 0; i < morceaux.size(); i++) {

            // Un morceau peut être sur plusieurs lignes
            String[] textes = morceaux.get(i).split("\n", -1);

            for (int j = 0; j < textes.length; j++) {

                if (j > 0) {
                    ligne = nouvelleLigne();
                }

                JLabel label = new JLabel(textes[j]);
                label.setFont(POLICE_CODE);

                ligne.add(label);
            }

            // Après chaque morceau, il y a un trou
            if (i < morceaux.size() - 1) {

                JTextField champ = new JTextField(7);
                champ.setFont(POLICE_CODE);

                zonesSaisie.add(champ);
                ligne.add(champ);
            }
        }

        messageLabel.setText(" ");
        explicationLabel.setText(" ");

        boutonValider.setEnabled(true);
        boutonIndice.setEnabled(true);
        boutonSuivant.setEnabled(false);

        // Mise à jour de l'affichage
        zoneCode.revalidate();
        zoneCode.repaint();
    }

    // Ajoute une ligne vide dans la zone de code
    private JPanel nouvelleLigne() {

        JPanel ligne = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 2));

        ligne.setBackground(Color.WHITE);

        zoneCode.add(ligne);

        return ligne;
    }

    // Affiche le nombre de tentatives restantes
    public void afficherTentatives(int restantes) {

        if (restantes > 1) {
            tentativesLabel.setText(restantes + " tentatives restantes");
        } else {
            tentativesLabel.setText(restantes + " tentative restante");
        }
    }

    // Retourne ce que l'utilisateur a écrit dans chaque case
    public List<String> getSaisies() {

        List<String> saisies = new ArrayList<>();

        for (JTextField champ : zonesSaisie) {
            saisies.add(champ.getText());
        }

        return saisies;
    }

    // Question finie : cases en vert ou rouge
    public void colorerChamps(boolean[] resultats) {

        marquerErreurs(resultats);

        for (JTextField champ : zonesSaisie) {
            champ.setEditable(false);
        }
    }

    // Première erreur : on peut corriger les cases rouges
    public void marquerErreurs(boolean[] resultats) {

        for (int i = 0; i < zonesSaisie.size(); i++) {

            JTextField champ = zonesSaisie.get(i);

            if (resultats[i]) {

                champ.setBackground(VERT);
                champ.setEditable(false);

            } else {

                champ.setBackground(ROUGE);
            }
        }
    }

    // Affiche un message avec une couleur
    public void afficherMessage(String message, Color couleur) {

        messageLabel.setForeground(couleur);
        messageLabel.setText(message);
    }

    // Affiche un indice
    public void afficherIndice(String indice) {

        afficherMessage("Indice : " + indice, COULEUR_INFO);
    }

    // Désactive le bouton indice
    public void desactiverIndice() {

        boutonIndice.setEnabled(false);
    }

    // Affiche la correction
    public void afficherCorrection(List<String> correction) {

        String texte = "Raté ! Correction : ";

        for (String reponse : correction) {
            texte += reponse + "  ";
        }

        afficherMessage(texte, COULEUR_ERREUR);
    }

    // Affiche une explication sur plusieurs lignes
    public void afficherExplication(String explication) {

        explicationLabel.setText(explication);
    }

    // Écran de fin avec le score
    public void afficherFinNiveau(
            String titreNiveau,
            int score,
            int scoreMax,
            boolean reussi) {

        titreLabel.setText(titreNiveau + " - Terminé");

        tentativesLabel.setText(" ");

        enonceLabel.setText(
                "Ton score : " + score + " / " + scoreMax + " points"
        );

        explicationLabel.setText(" ");

        zoneCode.removeAll();
        zonesSaisie.clear();

        zoneCode.revalidate();
        zoneCode.repaint();

        if (reussi) {

            afficherMessage("Partie réussie, bravo !", COULEUR_SUCCES);

        } else {

            afficherMessage(
                    "Il faut au moins 60 % pour réussir, tu peux recommencer.",
                    COULEUR_ERREUR
            );
        }

        boutonValider.setEnabled(false);
        boutonIndice.setEnabled(false);
        boutonSuivant.setEnabled(false);
    }

    // Question finie : on peut seulement passer à la suivante
    public void passerEnModeCorrection() {

        boutonValider.setEnabled(false);
        boutonIndice.setEnabled(false);
        boutonSuivant.setEnabled(true);
    }

    // Listeners des boutons pour le contrôleur
    public void addValiderListener(ActionListener listener) {
        boutonValider.addActionListener(listener);
    }

    public void addIndiceListener(ActionListener listener) {
        boutonIndice.addActionListener(listener);
    }

    public void addSuivantListener(ActionListener listener) {
        boutonSuivant.addActionListener(listener);
    }

    public void addRetourListener(ActionListener listener) {
        boutonRetour.addActionListener(listener);
    }

    // Getters pour les tests
    List<JTextField> getZonesSaisie() {
        return zonesSaisie;
    }

    JLabel getMessageLabel() {
        return messageLabel;
    }

    JLabel getTentativesLabel() {
        return tentativesLabel;
    }

    JTextArea getExplicationLabel() {
        return explicationLabel;
    }

    JButton getBoutonValider() {
        return boutonValider;
    }

    JButton getBoutonIndice() {
        return boutonIndice;
    }

    JButton getBoutonSuivant() {
        return boutonSuivant;
    }

    JButton getBoutonRetour() {
        return boutonRetour;
    }
}
