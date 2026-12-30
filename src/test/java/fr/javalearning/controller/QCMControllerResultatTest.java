package fr.javalearning.controller;

import static fr.javalearning.controller.SwingTestUtils.trouver;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import javax.swing.JCheckBox;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.javalearning.model.QCM;
import fr.javalearning.model.Question;
import fr.javalearning.view.QCMView;

public class QCMControllerResultatTest {
	// Faux écouteur pour le test
	private static class ResultatEnregistre implements ResultatListener {
		Question question;
		boolean reussie;
		int points;
		int appels;

		@Override
		public void questionTerminee(Question question, boolean reussie, int points) {
			this.question = question;
			this.reussie = reussie;
			this.points = points;
			this.appels++;
		}
	}

	private QCM qcm;
	private QCMView vue;
	private ResultatEnregistre ecouteur;

	@BeforeEach
	void setUp() {
		qcm = new QCM("q1", "Quels sont les types primitifs ?", "Indice", "int et boolean sont primitifs.", 10,
				Arrays.asList("int", "String", "boolean", "double"), Arrays.asList("int", "boolean", "double"));
		vue = new QCMView();
		QCMController controleur = new QCMController(List.of(qcm), vue);
		ecouteur = new ResultatEnregistre();
		controleur.setResultatListener(ecouteur);
	}

	// Coche seulemenent les propositions données
	private void cocher(String... propositions) {
		List<String> voulues = Arrays.asList(propositions);
		for (JCheckBox choix : trouver(vue, JCheckBox.class)) {
			choix.setSelected(voulues.contains(choix.getText()));
		}
	}

	@Test
	void bonneReponseAuPremierEssaiNotifie10Points() {
		cocher("int", "boolean", "double");

		vue.getBoutonValider().doClick();

		assertEquals(1, ecouteur.appels);
		assertSame(qcm, ecouteur.question);
		assertTrue(ecouteur.reussie);
		assertEquals(10, ecouteur.points);
	}

	@Test
	void premiereErreurNeNotifiePasEncore() {
		cocher("String");

		vue.getBoutonValider().doClick();

		assertEquals(0, ecouteur.appels);
	}

	@Test
	void deuxiemeErreurNotifieUnEchec() {
		cocher("String");

		vue.getBoutonValider().doClick();
		vue.getBoutonValider().doClick();

		assertEquals(1, ecouteur.appels);
		assertFalse(ecouteur.reussie);
		assertEquals(0, ecouteur.points);
	}
}
