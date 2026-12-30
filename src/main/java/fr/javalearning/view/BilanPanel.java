package fr.javalearning.view;

import java.awt.*;
import java.util.List;
import java.util.function.IntConsumer;
import javax.swing.*;

// Ecran de fin de série : score animé, étoiles et récapitulatif cliquable
public class BilanPanel extends JPanel {

    private static final Color BLEU = new Color(45, 91, 150);
    private static final Color VERT = new Color(35, 145, 90);
    private static final Color ROUGE = new Color(195, 65, 65);
    private static final Color OR = new Color(240, 180, 40);
    private static final Color GRIS = new Color(220, 228, 238);

    private final int pourcentage;
    private final boolean reussi;
    private int affiche = 0; // valeur animée, de 0 à pourcentage
    private final Timer animation;

    public BilanPanel(int score, int scoreMax, boolean reussi, List<Boolean> reussites,
                      IntConsumer revoir, Runnable recommencer) {
        this.pourcentage = scoreMax == 0 ? 0 : score * 100 / scoreMax;
        this.reussi = reussi;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);

        String message = pourcentage == 100 ? "Parfait, sans faute !"
                : reussi ? "Bravo, série réussie !"
                : "Presque ! Il faut 60 %, réessaie.";

        JPanel dessin = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dessiner((Graphics2D) g.create(), getWidth(), getHeight());
            }
        };
        dessin.setOpaque(false);
        dessin.setPreferredSize(new Dimension(300, 200));

        JLabel titre = new JLabel(message);
        titre.setFont(new Font("Arial", Font.BOLD, 20));
        titre.setForeground(reussi ? VERT : ROUGE);
        JLabel points = new JLabel(score + " / " + scoreMax + " pts  -  clique sur une question pour la revoir");
        points.setForeground(Color.GRAY);

        JPanel recap = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        recap.setOpaque(false);
        for (int i = 0; i < reussites.size(); i++) {
            int numero = i;
            JButton b = bouton("Q" + (i + 1) + (reussites.get(i) ? "  ✓" : "  ✗"),
                    reussites.get(i) ? VERT : ROUGE);
            b.addActionListener(e -> revoir.accept(numero));
            recap.add(b);
        }

        JButton encore = bouton("Recommencer", BLEU);
        encore.addActionListener(e -> recommencer.run());

        for (JComponent c : new JComponent[] {dessin, titre, points, recap, encore}) {
            c.setAlignmentX(CENTER_ALIGNMENT);
            add(c);
            add(Box.createVerticalStrut(8));
        }

        animation = new Timer(15, null);
        animation.addActionListener(e -> {
            if (affiche < pourcentage) {
                affiche++;
                repaint();
            } else {
                animation.stop();
            }
        });
        animation.start();
    }

    private JButton bouton(String texte, Color couleur) {
        JButton b = new JButton(texte);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setBackground(couleur);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void dessiner(Graphics2D g, int largeur, int hauteur) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int taille = 130;
        int x = (largeur - taille) / 2;

        // anneau du score
        g.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(GRIS);
        g.drawOval(x, 10, taille, taille);
        g.setColor(reussi ? VERT : ROUGE);
        g.drawArc(x, 10, taille, taille, 90, -affiche * 360 / 100);

        g.setFont(new Font("Arial", Font.BOLD, 30));
        String texte = affiche + " %";
        g.drawString(texte, (largeur - g.getFontMetrics().stringWidth(texte)) / 2, 85);

        // 1 étoile dès 30 %, 2 dès 60 %, 3 dès 90 %
        int[] seuils = {30, 60, 90};
        for (int i = 0; i < 3; i++) {
            g.setColor(affiche >= seuils[i] ? OR : GRIS);
            g.fillPolygon(etoile(largeur / 2 + (i - 1) * 50, 175, 20));
        }
        g.dispose();
    }

    private Polygon etoile(int cx, int cy, int rayon) {
        Polygon p = new Polygon();
        for (int i = 0; i < 10; i++) {
            double angle = Math.PI * i / 5 - Math.PI / 2;
            double r = i % 2 == 0 ? rayon : rayon / 2.2;
            p.addPoint((int) (cx + r * Math.cos(angle)), (int) (cy + r * Math.sin(angle)));
        }
        return p;
    }
}