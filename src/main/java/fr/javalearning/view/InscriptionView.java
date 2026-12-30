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
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class InscriptionView extends JPanel {

	private static final long serialVersionUID = 1L;

	private static final Color BLEU = new Color(45, 91, 150);
	private static final Color FOND = new Color(243, 246, 251);
	private static final Color GRIS = new Color(100, 110, 125);
	private static final Color ROUGE = new Color(195, 65, 65);
	private static final Color BORDURE = new Color(225, 231, 240);

	private final JTextField champPseudo = new JTextField(20);
	private final JPasswordField champMotDePasse = new JPasswordField(20);
	private final JPasswordField champConfirmation = new JPasswordField(20);
	private final JLabel labelErreur = new JLabel(" ");
	private final JButton boutonInscription;
	private final JButton boutonRetour;

	/**
	 * Constructeur de la page d'inscription
	 */
	public InscriptionView() {
		setLayout(new GridBagLayout());
		setBackground(FOND);

		JPanel carte = new JPanel(); // Partie centrale de la page, avec les éléments importants
		carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
		carte.setBackground(Color.WHITE);
		carte.setBorder(
				BorderFactory.createCompoundBorder(new LineBorder(BORDURE, 1, true), new EmptyBorder(30, 40, 30, 40)));

		JLabel titre = new JLabel("Créer un compte");
		titre.setFont(new Font("Arial", Font.BOLD, 26));
		titre.setForeground(BLEU);
		titre.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel sousTitre = new JLabel("Rejoins Java Learning et sauvegarde ta progression.");
		sousTitre.setFont(new Font("Arial", Font.PLAIN, 14));
		sousTitre.setForeground(GRIS);
		sousTitre.setAlignmentX(Component.LEFT_ALIGNMENT);

		styliserChamp(champPseudo);
		styliserChamp(champMotDePasse);
		styliserChamp(champConfirmation);

		labelErreur.setFont(new Font("Arial", Font.BOLD, 13));
		labelErreur.setForeground(ROUGE);
		labelErreur.setAlignmentX(Component.LEFT_ALIGNMENT);

		boutonInscription = creerBouton("Créer mon compte", BLEU, Color.WHITE);
		boutonRetour = creerBouton("Retour", new Color(230, 235, 243), BLEU);

		carte.add(titre);
		carte.add(Box.createVerticalStrut(6));
		carte.add(sousTitre);
		carte.add(Box.createVerticalStrut(24));
		carte.add(creerLabelChamp("Pseudo"));
		carte.add(Box.createVerticalStrut(6));
		carte.add(champPseudo);
		carte.add(Box.createVerticalStrut(16));
		carte.add(creerLabelChamp("Mot de passe"));
		carte.add(Box.createVerticalStrut(6));
		carte.add(champMotDePasse);
		carte.add(Box.createVerticalStrut(16));
		carte.add(creerLabelChamp("Confirmer le mot de passe"));
		carte.add(Box.createVerticalStrut(6));
		carte.add(champConfirmation);
		carte.add(Box.createVerticalStrut(12));
		carte.add(labelErreur);
		carte.add(Box.createVerticalStrut(12));
		carte.add(boutonInscription);
		carte.add(Box.createVerticalStrut(10));
		carte.add(boutonRetour);

		add(carte);
	}

	/**
	 * Crée un label affichant le texte voulu
	 * 
	 * @param texte txt en entée
	 * @return le JLabel avec le txt fourni
	 */
	private JLabel creerLabelChamp(String texte) {
		JLabel label = new JLabel(texte);
		label.setFont(new Font("Arial", Font.BOLD, 13));
		label.setForeground(GRIS);
		label.setAlignmentX(Component.LEFT_ALIGNMENT);
		return label;
	}

	/**
	 * Embellie un JTextField
	 * 
	 * @param champ JTextField a pimper
	 */
	private void styliserChamp(JTextField champ) {
		champ.setFont(new Font("Arial", Font.PLAIN, 15));
		champ.setBorder(
				BorderFactory.createCompoundBorder(new LineBorder(BORDURE, 1, true), new EmptyBorder(8, 10, 8, 10)));
		champ.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		champ.setAlignmentX(Component.LEFT_ALIGNMENT);
	}

	/**
	 * Méthode auxilliaire pour faciliter la création de boutons
	 * 
	 * @param texte        txt du futur bouton
	 * @param couleur      couleur du futur bouton
	 * @param couleurTexte couleur du txt du futur bouton
	 * @return bouton créé
	 */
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

	/** @return le pseudo saisi */
	public String getPseudo() {
		return champPseudo.getText();
	}

	/** @return le mdp saisi */
	public String getMotDePasse() {
		return new String(champMotDePasse.getPassword());
	}

	/** @return la confirmation du mot de passe saisie */
	public String getConfirmation() {
		return new String(champConfirmation.getPassword());
	}

	/**
	 * @return le message d'erreur affiché, ou une chaîne de caractère vide s'il n'y
	 *         en a pas
	 */
	public String getMessageErreur() {
		return labelErreur.getText().trim();
	}

	/**
	 * Affiche un message d'erreur sous les champs.
	 *
	 * @param message le message à afficher
	 */
	public void afficherErreur(String message) {
		labelErreur.setText(message);
	}

	/** Efface le message d'erreur. */
	public void effacerErreur() {
		labelErreur.setText(" ");
	}

	/** Vide les champs et le message d'erreur. */
	public void reinitialiser() {
		champPseudo.setText("");
		champMotDePasse.setText("");
		champConfirmation.setText("");
		effacerErreur();
	}

	/**
	 * Branche une action sur la demande d'inscription : clic sur le bouton ou
	 * touche Entrée dans l'un des deux champs. Utilisé notamment par
	 * UtilisateurController
	 *
	 * @param listener l'action à exécuter
	 */
	public void ajouterInscriptionListener(ActionListener listener) {
		boutonInscription.addActionListener(listener);
		champPseudo.addActionListener(listener);
		champMotDePasse.addActionListener(listener);
		champConfirmation.addActionListener(listener);
	}

	/**
	 * Branche une action sur le bouton « Retour». Utilisé notamment par
	 * UtilisateurController
	 *
	 * @param listener l'action à exécuter
	 */
	public void ajouterRetourListener(ActionListener listener) {
		boutonRetour.addActionListener(listener);
	}
}
