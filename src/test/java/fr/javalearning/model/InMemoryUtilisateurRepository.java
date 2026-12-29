package fr.javalearning.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository utilisé pour les tests (pour ne pas manipuler les vrais utilisateurs)
 */
public class InMemoryUtilisateurRepository implements UtilisateurRepository {
	private List<Utilisateur> comptes = new ArrayList<>();

	@Override
	public List<Utilisateur> charger() {
		return new ArrayList<>(comptes);
	}

	@Override
	public void sauvegarder(List<Utilisateur> utilisateurs) {
		comptes = new ArrayList<>(utilisateurs);

	}

}
