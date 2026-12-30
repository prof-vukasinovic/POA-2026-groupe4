package fr.javalearning.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.nio.file.Path;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import fr.javalearning.controller.UtilisateurController;
import fr.javalearning.controller.UtilisateurNavigationListener;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.JsonUtilisateurRepository;
import fr.javalearning.model.Utilisateur;

/**
 * Classe de test pour essayer le circuit de création d'un compte, connection, puis déconnection. Les comptes créés restent en mémoire même lorsque la fenêtre est fermée
 */
public class UtilisateurPreview {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Path fichier = Path.of(System.getProperty("java.io.tmpdir"), "preview-utilisateurs.json");
			GestionnaireUtilisateurs gestionnaire = new GestionnaireUtilisateurs(
					new JsonUtilisateurRepository(fichier));

			ConnexionView connexionView = new ConnexionView();
			InscriptionView inscriptionView = new InscriptionView();

			JLabel bienvenue = new JLabel("", SwingConstants.CENTER);
			JButton boutonDeconnexion = new JButton("Se déconnecter");
			JPanel accueil = new JPanel(new BorderLayout());
			accueil.add(bienvenue, BorderLayout.CENTER);
			accueil.add(boutonDeconnexion, BorderLayout.SOUTH);

			CardLayout cartes = new CardLayout();
			JPanel conteneur = new JPanel(cartes);
			conteneur.add(connexionView, "connexion");
			conteneur.add(inscriptionView, "inscription");
			conteneur.add(accueil, "accueil");

			UtilisateurController controleur = new UtilisateurController(gestionnaire, connexionView, inscriptionView,
					new UtilisateurNavigationListener() {
						@Override
						public void connexionReussie(Utilisateur utilisateur) {
							bienvenue.setText("Bienvenue " + utilisateur.getPseudo() + " !");
							cartes.show(conteneur, "accueil");
						}

						@Override
						public void deconnexionEffectuee() {
							cartes.show(conteneur, "connexion");
						}

						@Override
						public void versInscription() {
							cartes.show(conteneur, "inscription");
						}

						@Override
						public void versConnexion() {
							cartes.show(conteneur, "connexion");
						}
					});
			boutonDeconnexion.addActionListener(e -> controleur.deconnexion());

			JFrame fenetre = new JFrame("Java Learning - Comptes");
			fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
			fenetre.setContentPane(conteneur);
			fenetre.setSize(850, 600);
			fenetre.setLocationRelativeTo(null);
			fenetre.setVisible(true);
		});
	}
}
