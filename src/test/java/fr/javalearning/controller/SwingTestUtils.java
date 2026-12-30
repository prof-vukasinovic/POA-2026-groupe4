package fr.javalearning.controller;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * "boite à outil" pour les tests de UtilisateurControllerTest : sert à
 * retrouver tous les composants Swing d'une page
 */
final class SwingTestUtils {

	// Constructeur vide
	private SwingTestUtils() {
	}

	/**
	 * Parcourt toute une page pour trouver ses composants
	 * 
	 * @param conteneur page dont on veut avoir les composants
	 * @param type      classe du type Swing que l'on veut
	 * @return liste des composants de la page du type souhaité
	 */
	static <T extends Component> List<T> trouver(Container conteneur, Class<T> type) {
		List<T> resultat = new ArrayList<>();
		for (Component composant : conteneur.getComponents()) {
			if (type.isInstance(composant)) {
				resultat.add(type.cast(composant));
			}
			if (composant instanceof Container) {
				resultat.addAll(trouver((Container) composant, type));
			}
		}
		return resultat;
	}

	/**
	 * @param vue page
	 * @return champ de txt du pseudo
	 */
	static JTextField champPseudo(Container vue) {
		return trouver(vue, JTextField.class).stream().filter(c -> !(c instanceof JPasswordField)).findFirst()
				.orElseThrow();
	}

	/**
	 * @param vue    page
	 * @param indice
	 * @return champ de txt du mdp
	 */
	static JPasswordField champMotDePasse(Container vue, int indice) {
		return trouver(vue, JPasswordField.class).get(indice);
	}

	/**
	 * @param vue   page
	 * @param texte txt du bouton que l'on veut
	 * @return bouton avec le bon txt
	 */
	static JButton bouton(Container vue, String texte) {
		return trouver(vue, JButton.class).stream().filter(b -> texte.equals(b.getText())).findFirst().orElseThrow();
	}
}
