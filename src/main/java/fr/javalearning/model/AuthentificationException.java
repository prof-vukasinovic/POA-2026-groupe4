package fr.javalearning.model;

/**
 * Erreur de connextion ou d'inscription
 */
public class AuthentificationException extends Exception{
	
	private static final long serialVersionUID = 1L; //Variable obligatoire car Exception est une classe serialisable

    /**
     * @param message message d'erreur destiné à l'utilisateur
     */
    public AuthentificationException(String message) {
        super(message);
    }
}
