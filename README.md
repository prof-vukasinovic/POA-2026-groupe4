# POA-2026-groupe4
Groupe n°4 : Taha, Alexandre, Ramakichenane, Ilham

## Textes à trous (Rama)

L'utilisateur complète un bout de code avec des cases vides. Il a 2 essais et un indice par question.

- `QuestionATrous` : une question et la vérification des réponses
- `QuestionATrousView` : l'écran
- `QuestionATrousController` : réagit aux boutons et compte le score
- `NiveauLoader` et `QuestionFactory` : créent les questions à partir des fichiers JSON (`src/main/resources/niveaux`)

Points : 10 au 1er essai, 5 au 2e, 3 avec l'indice, 0 sinon. Il faut 60 % pour réussir le niveau.

![Diagramme de classes](texte_a-trou_uml.png)


## QCM (Ilham)

L'utilisateur répond à des questions à une ou plusieurs bonnes réponses. Il a 2 essais et un indice par question.

- `QCM` : une question, ses propositions et la vérification des réponses
- `QCMView` : l'écran
- `QCMController` : réagit aux boutons, gère la navigation et le score
- `BilanPanel` : l'écran de fin (score, étoiles, révision, recommencer)
- `ScoreService` : calcule les points

Points : 10 au 1er essai, 5 au 2e, 3 si l'indice est utilisé, 0 sinon. La série est réussie à partir de 60 %.

Pour tester la partie seule : lancer `QCMPreview`.

![Diagramme de classes QCM](uml_qcm.png)
