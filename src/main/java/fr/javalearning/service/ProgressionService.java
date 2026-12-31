package fr.javalearning.service;

import java.util.List;
import java.util.Objects;

import fr.javalearning.model.GestionnaireUtilisateurs;
import fr.javalearning.model.Niveau;
import fr.javalearning.model.Question;
import fr.javalearning.model.ResultatExercice;
import fr.javalearning.model.Utilisateur;

/**
 * Calcule la progression de l'utilisateur connecté : questions réussies,
 * niveaux terminés, et niveaux débloqués. Un niveau est terminé s'il est fait à
 * au moins 60%. Un niveau est débloqué s'il est le premier niveau, ou si le
 * précédent est terminé.
 */
public class ProgressionService {
	private final GestionnaireUtilisateurs gestionnaire;
	private final List<Niveau> niveaux;

	/**
	 * Constructeur de ProgressionService
	 * 
	 * @param gestionnaire gestionnaire des comptes, connaît l'utilisateur connecté
	 * @param niveaux      les niveaux dans l'ordre du parcours
	 */
	public ProgressionService(GestionnaireUtilisateurs gestionnaire, List<Niveau> niveaux) {
		this.gestionnaire = gestionnaire;
		this.niveaux = List.copyOf(niveaux);
	}

	/**
	 * @return le nombre de niveaux du parcours
	 */
	public int getNbNiveaux() {
		return niveaux.size();
	}

	/**
	 * 
	 * @param indexNiveau numéro du niveau
	 * @return le nombre de questions réussies du niveau par l'utilisateur connecté
	 *         (ou 0 si persone n'est connecté)
	 */
	public int getNbQuestionsReussies(int indexNiveau) {
		Niveau niveau = niveaux.get(Objects.checkIndex(indexNiveau, niveaux.size()));
		Utilisateur utilisateur = gestionnaire.getUtilisateurCourant();
		if (utilisateur == null) {
			return 0;
		}
		int reussies = 0;
		for (Question question : niveau.getQuestions()) {
			if (utilisateur.aReussi(question.getId())) {
				reussies++;
			}
		}
		return reussies;
	}

	/**
	 * @param indexNiveau numéro du niveau
	 * @return pourcentage de questions réussies
	 */
	public int getPourcentage(int indexNiveau) {
		int total = niveaux.get(Objects.checkIndex(indexNiveau, niveaux.size())).getNbQuestions();
		if (total == 0) {
			return 0;
		}
		return getNbQuestionsReussies(indexNiveau) * 100 / total;
	}

	/**
	 * @param indexNiveau numéro du niveau
	 * @return true si au moins 60% des questions sont réussies, false sinon
	 */
	public boolean estTermine(int indexNiveau) {
		Niveau niveau = niveaux.get(Objects.checkIndex(indexNiveau, niveaux.size()));
		return niveau.getNbQuestions() > 0 && getPourcentage(indexNiveau) >= ResultatExercice.SEUIL_REUSSITE;
	}

	/**
	 * @param indexNiveau numéro du niveau
	 * @return true si niveau est accessible (premier ou précédent terminé), false
	 *         sinon
	 */
	public boolean estDebloque(int indexNiveau) {
		Objects.checkIndex(indexNiveau, niveaux.size());
		return indexNiveau == 0 || estTermine(indexNiveau - 1);
	}

	/**
	 * @return le nombre de niveaux terminés par l'utilisateur connecté
	 */
	public int getNbNiveauxTermines() {
		int termines = 0;
		for (int i = 0; i < niveaux.size(); i++) {
			if (estTermine(i)) {
				termines++;
			}
		}
		return termines;
	}
}
