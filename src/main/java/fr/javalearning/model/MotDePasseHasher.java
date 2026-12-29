package fr.javalearning.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * Calcul et vérification des empreintes des mdp, en SHA-256
 */
public final class MotDePasseHasher {
	
	private MotDePasseHasher() {}
	
	/**
	 * 
	 * Calcule l'empreinte SHA-256 d'un mdp
	 * 
	 * @param mdp en clair
	 * @return empreinte en hexadecimal
	 */
	public static String hasher(String mdp) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256"); //md est un objet capable de calculer une empreinte de mdp
			byte[] octet = md.digest(mdp.getBytes(StandardCharsets.UTF_8)); //on travaille sur les octet de mdp, pas mdp en tant que tel
			return HexFormat.of().formatHex(octet); //on retourne en format hexadecimal
		}catch(NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 indisponible", e);
		}
	}
	
	/**
	 * Vérifie qu'un mdp correspond à une empreinte
	 * 
	 * @param mdp mot de passe saisi
	 * @param hash empreinte enregistrée
	 * @return true si mdp correct, false sinon
	 */
	public static boolean verifier(String mdp, String hash) {
		return hasher(mdp).equals(hash);
	}
}
