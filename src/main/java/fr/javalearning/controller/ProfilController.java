package fr.javalearning.controller;

import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.SessionListener;
import fr.javalearning.model.Utilisateur;
import fr.javalearning.service.ProgressionService;
import fr.javalearning.view.ProfilView;

public class ProfilController implements SessionListener{
	private final ProfilView vue;
    private final ProgressionService progression;
    
    /**
     * Constructeur du controller
     * 
     * @param gestionnaire gestionnaire des comptes
     * @param progression calcul de la progression
     * @param vue page de profil
     * @param utilisateurController controller chargé de la déconnexion
     */
    public ProfilController(GestionnaireUtilisateurs gestionnaire, ProgressionService progression,
            ProfilView vue, UtilisateurController utilisateurController) {
        this.vue = vue;
        this.progression = progression;

        gestionnaire.ajouterListener(this);
        vue.ajouterDeconnexionListener(e -> utilisateurController.deconnexion());
        afficher(gestionnaire.getUtilisateurCourant());
    }
    
    @Override
    public void utilisateurChange(Utilisateur utilisateur) {
        afficher(utilisateur);
    }

    private void afficher(Utilisateur utilisateur) {
        if (utilisateur == null) {
            vue.afficherAucunUtilisateur();
        } else {
            vue.afficherProfil(
                    utilisateur.getPseudo(),
                    utilisateur.getScoreTotal(),
                    utilisateur.getQuestionsReussies().size(),
                    progression.getNbNiveauxTermines(),
                    progression.getNbNiveaux());
        }
    }
}
