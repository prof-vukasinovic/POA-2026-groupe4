package fr.javalearning.model;

import java.util.HashSet;
import java.util.Set;

//Ctrl + Maj + O pour ajouter les imports automatiquement

public class Utilisateur {
	private final String id;
	private final String pseudo;
	private final String motDePasseHash; //empreinte du mdp, pas le mdp en tant que tel, pour des raisons de sécurité
	private int scoreTotal;
	private final Set<String> questionsReussies = new HashSet<>(); //final car le contenu sera modifié, mais pas la référence de notre Set de questions
	//HashSet au lieu d'une List pour ne pas avoir de doublons
	
	
	//Alt+ maj + J pour avoir le squelette du commentaire Javadoc
	
	/**Constructeur de l'utilisateur
	 * 
	 * @param id identifiant unique du compte
	 * @param pseudo 
	 * @param motDePasseHash empreinte du mdp 
	 * 
	 */
	public Utilisateur(String id, String pseudo, String motDePasseHash) {
		this.id = id;
		this.pseudo = pseudo;
		this.motDePasseHash = motDePasseHash;
	}
	
	/**
	 * 
	 * Recrée un utilisateur existant, depuis le stockage
	 * 
	 * @param id identifiant unique
	 * @param pseudo
	 * @param motDePasseHash empreinte du mdp
	 * @param scoreTotal
	 * @param questionsReussies ids des questions réussies
	 */
	public Utilisateur(String id, String pseudo, String motDePasseHash, int scoreTotal, Set<String> questionsReussies) {
		this(id, pseudo, motDePasseHash);
		this.scoreTotal = scoreTotal;
		this.questionsReussies.addAll(questionsReussies);
	}
	
	
	/**@return le pseudo*/
	public String getPseudo() {
		return this.pseudo;
	}
	
	/**@return l'empreinte du mdp*/
	public String getMotDePasseHash() {
		return this.motDePasseHash;
	}
	
	/**@return le score total*/
	public int getScoreTotal() {
		return this.scoreTotal;
	}
	
	public String getId() {
		return this.id;
	}
	
	/**@return une COPIE des ids des questions réussies*/
	public Set<String> getQuestionsReussies() {
		return new HashSet<>(questionsReussies);
	}
	
	/**
	 * Renseigne si question a été réussie ou non
	 * 
	 * @param idQuestion identifiant de la question
	 * @return true si réussie
	 * */
	public boolean aReussi(String idQuestion) {
		return questionsReussies.contains(idQuestion);
	}
	
	/**
	 * Si une question n'a pas encore été réussie, elle est ajoutée à questionsReussies, et incrémente scoreTotal
	 * 
	 * @param idQuestion id de la question réussie
	 * @param points points de la question ajoutés au score
	 * */
	public void enregistrerReussite(String idQuestion, int points) {
		if(questionsReussies.add(idQuestion)) {
			scoreTotal += points;
		}
	}
}
