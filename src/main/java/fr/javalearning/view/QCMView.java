package fr.javalearning.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import fr.javalearning.model.QCM;

public class QCMView extends JPanel {

    private JLabel labelTitre;
    private JLabel labelNiveau;
    private JLabel labelProgression;
    private JLabel labelScore;
    private JLabel labelEnonce;
    private JLabel labelResultat;
    private JLabel labelExplication;
    private JLabel labelConsigne;
    private JScrollPane defilement;
    private JScrollPane bilan;

    private JPanel panelPropositions;
    private List<JCheckBox> cases;
    private List<JPanel> cartesReponses;

    private JButton boutonValider;
    private JButton boutonIndice;
    private JButton boutonPrecedent;
    private JButton boutonSuivant;
    private JButton boutonTerminer;
    private JButton boutonRetour;

    private JProgressBar barreProgression;

    private final Color bleu = new Color(45, 91, 150);
    private final Color fond = new Color(243, 246, 251);
    private final Color gris = new Color(100, 110, 125);
    private final Color vert = new Color(35, 145, 90);
    private final Color rouge = new Color(195, 65, 65);
    private final Color bleuClair = new Color(235, 243, 253);
    private final Color bordure = new Color(225, 231, 240);

    public QCMView() {

        setLayout(new BorderLayout(20, 15));
        setBackground(fond);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        cases = new ArrayList<>();
        cartesReponses = new ArrayList<>();

        JPanel panelHaut = new JPanel(new BorderLayout(10, 15));
        panelHaut.setOpaque(false);

        labelTitre = new JLabel("Java Learning");
        labelTitre.setFont(new Font("Arial", Font.BOLD, 26));
        labelTitre.setForeground(bleu);

        labelNiveau = new JLabel("Niveau 1");
        labelNiveau.setFont(new Font("Arial", Font.BOLD, 13));
        labelNiveau.setForeground(bleu);
        labelNiveau.setOpaque(true);
        labelNiveau.setBackground(bleuClair);
        labelNiveau.setBorder(new EmptyBorder(8, 14, 8, 14));

        JPanel panelTitre = new JPanel(new BorderLayout());
        panelTitre.setOpaque(false);
        panelTitre.add(labelTitre, BorderLayout.WEST);
        panelTitre.add(labelNiveau, BorderLayout.EAST);

        labelProgression = new JLabel("Question 1 / 5");
        labelProgression.setFont(new Font("Arial", Font.BOLD, 14));
        labelProgression.setForeground(gris);

        labelScore = new JLabel("Score : 0 / 50 pts");
        labelScore.setFont(new Font("Arial", Font.BOLD, 15));
        labelScore.setForeground(vert);

        JPanel panelInformations = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 20, 0)
        );
        panelInformations.setOpaque(false);
        panelInformations.add(labelScore);
        panelInformations.add(labelProgression);

        JPanel panelEntete = new JPanel(new BorderLayout(0, 12));
        panelEntete.setOpaque(false);
        panelEntete.add(panelTitre, BorderLayout.NORTH);
        panelEntete.add(panelInformations, BorderLayout.CENTER);

        barreProgression = new JProgressBar(0, 100);
        barreProgression.setValue(0);
        barreProgression.setStringPainted(false);
        barreProgression.setForeground(bleu);
        barreProgression.setBackground(new Color(220, 228, 238));
        barreProgression.setPreferredSize(new Dimension(100, 9));
        barreProgression.setBorderPainted(false);

        panelHaut.add(panelEntete, BorderLayout.NORTH);
        panelHaut.add(barreProgression, BorderLayout.SOUTH);

        add(panelHaut, BorderLayout.NORTH);

        JPanel carte = new JPanel();
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
        carte.setBackground(Color.WHITE);
        carte.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(bordure, 1, true),
                new EmptyBorder(28, 30, 28, 30)
        ));

        labelEnonce = new JLabel("Question");
        labelEnonce.setFont(new Font("Arial", Font.BOLD, 20));
        labelEnonce.setForeground(new Color(35, 45, 60));
        labelEnonce.setAlignmentX(Component.LEFT_ALIGNMENT);

        labelConsigne = new JLabel(
                "Sélectionne la ou les bonnes réponses."
        );
        labelConsigne.setFont(new Font("Arial", Font.PLAIN, 14));
        labelConsigne.setForeground(gris);
        labelConsigne.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelPropositions = new JPanel();
        panelPropositions.setLayout(
                new BoxLayout(panelPropositions, BoxLayout.Y_AXIS)
        );
        panelPropositions.setBackground(Color.WHITE);
        panelPropositions.setAlignmentX(Component.LEFT_ALIGNMENT);

        labelResultat = new JLabel(" ");
        labelResultat.setFont(new Font("Arial", Font.BOLD, 15));
        labelResultat.setAlignmentX(Component.LEFT_ALIGNMENT);

        labelExplication = new JLabel(" ");
        labelExplication.setFont(new Font("Arial", Font.PLAIN, 14));
        labelExplication.setForeground(gris);
        labelExplication.setAlignmentX(Component.LEFT_ALIGNMENT);

        carte.add(labelEnonce);
        carte.add(Box.createVerticalStrut(14));
        carte.add(labelConsigne);
        carte.add(Box.createVerticalStrut(24));
        carte.add(panelPropositions);
        carte.add(Box.createVerticalStrut(18));
        carte.add(labelResultat);
        carte.add(Box.createVerticalStrut(8));
        carte.add(labelExplication);

        defilement = new JScrollPane(carte);
        defilement.setBorder(null);
        defilement.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        defilement.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        defilement.getVerticalScrollBar().setUnitIncrement(16);
        defilement.getViewport().setBackground(Color.WHITE);

        add(defilement, BorderLayout.CENTER);

        JPanel panelBas = new JPanel(new BorderLayout());
        panelBas.setOpaque(false);

        JPanel panelActions = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );
        panelActions.setOpaque(false);

        boutonIndice = creerBouton(
                "Indice", new Color(230, 235, 243), bleu
        );

        boutonValider = creerBouton(
                "Vérifier ma réponse", bleu, Color.WHITE
        );

        panelActions.add(boutonIndice);
        panelActions.add(boutonValider);

        JPanel panelNavigation = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        panelNavigation.setOpaque(false);

        boutonPrecedent = creerBouton(
                "Précédent", new Color(230, 235, 243), bleu
        );

        boutonSuivant = creerBouton(
                "Suivant", bleu, Color.WHITE
        );

        boutonTerminer = creerBouton("Terminer", vert, Color.WHITE);
        boutonTerminer.setEnabled(false);

        boutonRetour = creerBouton(
                "Retour", new Color(230, 235, 243), bleu
        );

        panelActions.add(boutonRetour, 0);

        panelNavigation.add(boutonPrecedent);
        panelNavigation.add(boutonSuivant);
        panelNavigation.add(boutonTerminer);

        panelBas.add(panelActions, BorderLayout.WEST);
        panelBas.add(panelNavigation, BorderLayout.EAST);

        add(panelBas, BorderLayout.SOUTH);
    }

    private JButton creerBouton(
            String texte, Color couleur, Color couleurTexte
    ) {

        JButton bouton = new JButton(texte);
        bouton.setFont(new Font("Arial", Font.BOLD, 13));
        bouton.setBackground(couleur);
        bouton.setForeground(couleurTexte);
        bouton.setFocusPainted(false);
        bouton.setBorder(new EmptyBorder(12, 20, 12, 20));
        bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bouton.setOpaque(true);

        return bouton;
    }

    public void afficherQuestion(
            QCM qcm,
            int numero,
            int total,
            List<String> reponsesSauvegardees,
            boolean corrigee,
            boolean correcte
    ) {

        montrerBilan(null);

        labelEnonce.setText(enHtml(qcm.getEnonce()));
        labelConsigne.setVisible(true);
        boutonIndice.setEnabled(!corrigee);

        labelProgression.setText(
                "Question " + numero + " / " + total
        );

        panelPropositions.removeAll();
        cases.clear();
        cartesReponses.clear();

        for (String proposition : qcm.getPropositions()) {

            JCheckBox choix = new JCheckBox(proposition);

            choix.setFont(new Font("Arial", Font.PLAIN, 15));
            choix.setForeground(new Color(45, 55, 70));
            choix.setOpaque(false);
            choix.setFocusPainted(false);
            choix.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JPanel carteReponse = new JPanel(new BorderLayout());
            carteReponse.setBackground(Color.WHITE);
            carteReponse.setBorder(creerBordure(bordure));
            carteReponse.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 52)
            );
            carteReponse.setAlignmentX(Component.LEFT_ALIGNMENT);

            if (reponsesSauvegardees != null
                    && reponsesSauvegardees.contains(proposition)) {

                choix.setSelected(true);
                appliquerStyle(carteReponse, bleuClair, bleu);
            }

            if (corrigee) {

                if (qcm.getBonnesReponses().contains(proposition)) {

                    appliquerStyle(
                            carteReponse,
                            new Color(232, 247, 238),
                            vert
                    );

                    choix.setForeground(vert);

                } else if (choix.isSelected()) {

                    appliquerStyle(
                            carteReponse,
                            new Color(252, 237, 237),
                            rouge
                    );

                    choix.setForeground(rouge);
                }

                choix.setEnabled(false);

            } else {

                choix.addItemListener(e -> {

                    if (choix.isSelected()) {
                        appliquerStyle(carteReponse, bleuClair, bleu);
                    } else {
                        appliquerStyle(carteReponse, Color.WHITE, bordure);
                    }
                });
            }

            carteReponse.add(choix, BorderLayout.CENTER);

            cases.add(choix);
            cartesReponses.add(carteReponse);

            panelPropositions.add(carteReponse);
            panelPropositions.add(Box.createVerticalStrut(9));
        }

        labelResultat.setText(" ");
        labelExplication.setText(" ");

        if (corrigee) {

            if (correcte) {
                afficherResultat("Bonne réponse ! Bravo !", true);
            } else {
                afficherResultat("Voici la correction.", false);
            }

            afficherExplication(qcm.getExplication());
            boutonValider.setEnabled(false);

        } else {
            boutonValider.setEnabled(true);
        }

        revalidate();
        repaint();
    }

    public void afficherProgression(int terminees, int total) {

        if (total > 0) {
            int progression = (terminees * 100) / total;
            barreProgression.setValue(progression);
        } else {
            barreProgression.setValue(0);
        }
    }

    private javax.swing.border.Border creerBordure(Color couleur) {
        return BorderFactory.createCompoundBorder(
                new LineBorder(couleur, 1, true),
                new EmptyBorder(12, 14, 12, 14)
        );
    }

    private void appliquerStyle(
            JPanel carte, Color couleurFond, Color couleurBordure
    ) {

        carte.setBackground(couleurFond);
        carte.setBorder(creerBordure(couleurBordure));
        carte.repaint();
    }

    public void afficherTentativeIncorrecte(
            QCM qcm, List<String> reponses
    ) {

        for (int i = 0; i < cases.size(); i++) {

            JCheckBox choix = cases.get(i);
            JPanel carte = cartesReponses.get(i);

            if (reponses.contains(choix.getText())) {
                choix.setForeground(bleu);
                appliquerStyle(carte, bleuClair, bleu);
            } else {
                choix.setForeground(new Color(45, 55, 70));
                appliquerStyle(carte, Color.WHITE, bordure);
            }
        }

        afficherResultat(
                "Ta réponse n'est pas correcte pour le moment. "
                + "Vérifie bien chaque proposition. "
                + "Il te reste une tentative.",
                false
        );

        revalidate();
        repaint();
    }

    public void afficherCorrectionFinale(QCM qcm) {

        for (int i = 0; i < cases.size(); i++) {

            JCheckBox choix = cases.get(i);
            JPanel carte = cartesReponses.get(i);

            if (qcm.getBonnesReponses().contains(choix.getText())) {

                choix.setForeground(vert);

                appliquerStyle(
                        carte,
                        new Color(232, 247, 238),
                        vert
                );

            } else if (choix.isSelected()) {

                choix.setForeground(rouge);

                appliquerStyle(
                        carte,
                        new Color(252, 237, 237),
                        rouge
                );
            }

            choix.setEnabled(false);
        }

        afficherResultat("Voici la correction.", false);
        afficherExplication(qcm.getExplication());
        boutonValider.setEnabled(false);
        boutonIndice.setEnabled(false);

        revalidate();
        repaint();
    }

    public List<String> getReponsesSelectionnees() {

        List<String> reponses = new ArrayList<>();

        for (JCheckBox choix : cases) {
            if (choix.isSelected()) {
                reponses.add(choix.getText());
            }
        }

        return reponses;
    }

    public void afficherResultat(String message, boolean correcte) {
        labelResultat.setText(message);
        labelResultat.setForeground(correcte ? vert : rouge);
    }

    public void afficherExplication(String explication) {

        if (explication == null || explication.isEmpty()) {
            labelExplication.setText(" ");
        } else {
            labelExplication.setText(enHtml(explication));
        }
    }

    public void afficherIndice(String indice) {

        JOptionPane.showMessageDialog(
                this,
                indice,
                "Indice",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void afficherScore(int score, int scoreMax) {
        labelScore.setText(
                "Score : " + score + " / " + scoreMax + " pts"
        );
    }

    public void afficherNiveau(String titreNiveau) {
        labelNiveau.setText(titreNiveau);
    }

    // Echappe les caracteres speciaux : sans cela, "i < 4" est mal affiche
    private String enHtml(String texte) {
        String propre = texte.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
        return "<html><div style='width:500px'>" + propre + "</div></html>";
    }

    public void afficherFinSerie(int score, int scoreMax, boolean reussi,
            List<Boolean> reussites, java.util.function.IntConsumer revoir,
            Runnable recommencer) {
        montrerBilan(new BilanPanel(
                score, scoreMax, reussi, reussites, revoir, recommencer));
    }

    // Remplace la carte question par le bilan (null = revenir à la question)
    private void montrerBilan(BilanPanel nouveau) {
        if (bilan != null) {
            remove(bilan);
        }
        bilan = nouveau == null ? null : new JScrollPane(nouveau);
        boolean question = nouveau == null;
        defilement.setVisible(question);
        add(question ? defilement : bilan, BorderLayout.CENTER);

        for (JComponent c : new JComponent[] {boutonIndice, boutonValider,
                boutonPrecedent, boutonSuivant, boutonTerminer, labelProgression}) {
            c.setVisible(question);
        }
        revalidate();
        repaint();
    }

    public void afficherAucunQCM() {
        viderQuestion("Aucun QCM dans ce niveau.");
        labelProgression.setText(" ");
        afficherScore(0, 0);
    }

    private void viderQuestion(String message) {
        labelEnonce.setText(message);
        labelConsigne.setVisible(false);
        panelPropositions.removeAll();
        cases.clear();
        cartesReponses.clear();
        labelResultat.setText(" ");
        labelExplication.setText(" ");
        boutonValider.setEnabled(false);
        boutonIndice.setEnabled(false);
        activerNavigation(false, false);
        activerFin(false);
        revalidate();
        repaint();
    }

    public void activerFin(boolean actif) {
        boutonTerminer.setEnabled(actif);
    }

    public JButton getBoutonTerminer() {
        return boutonTerminer;
    }

    public JButton getBoutonRetour() {
        return boutonRetour;
    }

    public JButton getBoutonValider() {
        return boutonValider;
    }

    public JButton getBoutonIndice() {
        return boutonIndice;
    }

    public JButton getBoutonPrecedent() {
        return boutonPrecedent;
    }

    public JButton getBoutonSuivant() {
        return boutonSuivant;
    }

    public void activerValidation(boolean actif) {
        boutonValider.setEnabled(actif);
    }

    public void activerNavigation(boolean precedent, boolean suivant) {
        boutonPrecedent.setEnabled(precedent);
        boutonSuivant.setEnabled(suivant);
    }
}