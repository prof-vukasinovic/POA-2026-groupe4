package fr.javalearning.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import fr.javalearning.controller.ProfilController;
import fr.javalearning.controller.UtilisateurController;
import fr.javalearning.controller.UtilisateurNavigationListener;
import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.JsonUtilisateurRepository;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.NiveauLoader;
import fr.javalearning.model.Question;
import fr.javalearning.model.Utilisateur;
import fr.javalearning.service.ProgressionService;

/**
 * Classe de test pour essayer le circuit de création d'un compte, connection, puis déconnection. Les comptes créés restent en mémoire même lorsque la fenêtre est fermée
 */
public class UtilisateurPreview {
	public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        	GestionnaireUtilisateurs gestionnaire = new GestionnaireUtilisateurs(
        	        new JsonUtilisateurRepository(JsonUtilisateurRepository.cheminParDefaut())); //les comptes seront sauvegardés dans ~/.java-learning/utilisateurs.json
            List<Niveau> niveaux = NiveauLoader.chargerTous();
            ProgressionService progression = new ProgressionService(gestionnaire, niveaux);

            ConnexionView connexionView = new ConnexionView();
            InscriptionView inscriptionView = new InscriptionView();
            ProfilView profilView = new ProfilView();

            CardLayout cartes = new CardLayout();
            JPanel conteneur = new JPanel(cartes);
            conteneur.add(connexionView, "connexion");
            conteneur.add(inscriptionView, "inscription");
            conteneur.add(profilView, "profil");

            UtilisateurController utilisateurController = new UtilisateurController(
                    gestionnaire, connexionView, inscriptionView,
                    new UtilisateurNavigationListener() {
                        @Override
                        public void connexionReussie(Utilisateur utilisateur) {
                            cartes.show(conteneur, "profil");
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
            new ProfilController(gestionnaire, progression, profilView, utilisateurController);
            
            JFrame fenetre = new JFrame("Java Learning - Comptes");
            
            profilView.ajouterRetourListener(e -> fenetre.dispose()); //ferme la preview

            // Bouton de test : simule la réussite de la question suivante du niveau 1
            AtomicInteger suivante = new AtomicInteger();
            JButton simuler = new JButton("Simuler une question réussie (niveau 1, +10 pts)");
            simuler.addActionListener(e -> {
                List<Question> questions = niveaux.get(0).getQuestions();
                if (suivante.get() < questions.size()) {
                    gestionnaire.enregistrerReussite(questions.get(suivante.getAndIncrement()).getId(), 10);
                }
            });

            JPanel racine = new JPanel(new BorderLayout());
            racine.add(conteneur, BorderLayout.CENTER);
            racine.add(simuler, BorderLayout.SOUTH);

            fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            fenetre.setContentPane(racine);
            fenetre.setSize(850, 650);
            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        });
    }
}
