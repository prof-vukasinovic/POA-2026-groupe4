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
import javax.swing.JProgressBar;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Page du profil de l'utilisateur connecté : pseudo, score, progression
 * (valeurs à afficher données par le contrôleur) Suis la même structure que
 * ConnexionView
 */
public class ProfilView extends JPanel {
	private static final long serialVersionUID = 1L;

	private static final Color BLEU = new Color(45, 91, 150);
	private static final Color FOND = new Color(243, 246, 251);
	private static final Color GRIS = new Color(100, 110, 125);
	private static final Color VERT = new Color(35, 145, 90);
	private static final Color BORDURE = new Color(225, 231, 240);

	private final JLabel labelPseudo = new JLabel();
	private final JLabel labelScore = new JLabel();
	private final JLabel labelQuestions = new JLabel();
	private final JLabel labelNiveaux = new JLabel();
	private final JProgressBar barreProgression = new JProgressBar(0, 100);
	private final JButton boutonDeconnexion;
	private final JButton boutonRetour;

	/**
	 * Construction de la page de profil
	 */
	public ProfilView() {
		setLayout(new GridBagLayout());
		setBackground(FOND);

		JPanel carte = new JPanel();
		carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
		carte.setBackground(Color.WHITE);
		carte.setBorder(
				BorderFactory.createCompoundBorder(new LineBorder(BORDURE, 1, true), new EmptyBorder(30, 40, 30, 40)));

		JLabel titre = new JLabel("Mon profil");
		titre.setFont(new Font("Arial", Font.BOLD, 26));
		titre.setForeground(BLEU);
		titre.setAlignmentX(Component.LEFT_ALIGNMENT);

		styliserLabel(labelPseudo, new Color(35, 45, 60), Font.BOLD, 22);
		styliserLabel(labelScore, VERT, Font.BOLD, 16);
		styliserLabel(labelQuestions, GRIS, Font.PLAIN, 15);
		styliserLabel(labelNiveaux, GRIS, Font.PLAIN, 15);

		barreProgression.setForeground(BLEU);
		barreProgression.setBackground(new Color(220, 228, 238));
		barreProgression.setBorderPainted(false);
		barreProgression.setMaximumSize(new Dimension(Integer.MAX_VALUE, 9));
		barreProgression.setPreferredSize(new Dimension(300, 9));
		barreProgression.setAlignmentX(Component.LEFT_ALIGNMENT);

		boutonDeconnexion = creerBouton("Se déconnecter", BLEU, Color.WHITE);
		boutonRetour = creerBouton("Retour au menu", new Color(230, 235, 243), BLEU);

		afficherAucunUtilisateur();

		carte.add(Box.createHorizontalStrut(320)); // largeur minimale de la carte
		carte.add(titre);
		carte.add(Box.createVerticalStrut(20));
		carte.add(labelPseudo);
		carte.add(Box.createVerticalStrut(14));
		carte.add(labelScore);
		carte.add(Box.createVerticalStrut(18));
		carte.add(labelQuestions);
		carte.add(Box.createVerticalStrut(6));
		carte.add(labelNiveaux);
		carte.add(Box.createVerticalStrut(10));
		carte.add(barreProgression);
		carte.add(Box.createVerticalStrut(26));
		carte.add(boutonDeconnexion);
		carte.add(Box.createVerticalStrut(10));
		carte.add(boutonRetour);

		add(carte);
	}

	private void styliserLabel(JLabel label, Color couleur, int style, int taille) {
		label.setFont(new Font("Arial", style, taille));
		label.setForeground(couleur);
		label.setAlignmentX(Component.LEFT_ALIGNMENT);
	}

	private JButton creerBouton(String texte, Color couleur, Color couleurTexte) {
		JButton bouton = new JButton(texte);
		bouton.setFont(new Font("Arial", Font.BOLD, 13));
		bouton.setBackground(couleur);
		bouton.setForeground(couleurTexte);
		bouton.setFocusPainted(false);
		bouton.setBorder(new EmptyBorder(12, 20, 12, 20));
		bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		bouton.setOpaque(true);
		bouton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
		bouton.setAlignmentX(Component.LEFT_ALIGNMENT);
		return bouton;
	}

	/**
	 * Affiche le profil d'un utilisateur
	 * 
	 * @param pseudo            pseudo du compte
	 * @param score             score du compte
	 * @param questionsReussies nb de questions réussies
	 * @param niveauxTermines   nb de niveaux terminés
	 * @param nbNiveaux         nb total de niveaux
	 */
	public void afficherProfil(String pseudo, int score, int questionsReussies, int niveauxTermines, int nbNiveaux) {
		labelPseudo.setText(pseudo);
		labelScore.setText("Score total : " + score + " pts");
		labelQuestions.setText("Questions réussies : " + questionsReussies);
		labelNiveaux.setText("Niveaux terminés : " + niveauxTermines + " / " + nbNiveaux);
		barreProgression.setValue(nbNiveaux == 0 ? 0 : niveauxTermines * 100 / nbNiveaux);
	}

	/**
	 * Affiche un profil vide, pour quand personne n'est connecté
	 */
	public void afficherAucunUtilisateur() {
		labelPseudo.setText("Aucun utilisateur connecté");
		labelScore.setText("Score total : -");
		labelQuestions.setText("Questions réussies : -");
		labelNiveaux.setText("Niveaux terminés : -");
		barreProgression.setValue(0);
	}

	/**
	 * @return le texte affiché pour le pseudo
	 */
	public String getTextePseudo() {
		return labelPseudo.getText();
	}

	/**
	 * @return le texte affiché pour le score
	 */
	public String getTexteScore() {
		return labelScore.getText();
	}

	/**
	 * @return le texte affiché pour les questions réussies
	 */
	public String getTexteQuestions() {
		return labelQuestions.getText();
	}

	/**
	 * @return le texte affiché pour les niveaux finis
	 */
	public String getTexteNiveaux() {
		return labelNiveaux.getText();
	}

	/**
	 * Connecte une action au bouton de déconnection
	 * 
	 * @param listener action à faire
	 */
	public void ajouterDeconnexionListener(ActionListener listener) {
		boutonDeconnexion.addActionListener(listener);
	}

	/**
	 * Connecte une actionau bouton de retour
	 * 
	 * @param listener action à faire
	 */
	public void ajouterRetourListener(ActionListener listener) {
		boutonRetour.addActionListener(listener);
	}
}
