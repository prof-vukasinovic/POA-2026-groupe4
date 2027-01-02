# POA-2026-groupe4
Groupe n°4 : Taha, Alexandre, Ramakichenane, Ilham

##Lancer Java Learning
1. Prérequis : Avoir au moins la version 17 de Java
2. Télécharger java-learning.jar dans l'onget Releases du dépôt Git
3. Lancer le .jar avec java -jar java-learning.jar

Cela affiche une page d'accueil avec 3 boutons : chacun ouvre une partie de l'application dans une nouvelle fenêtre. Fermer l'accueil arrête l'application.
Les trois parties sont séparées : les résultats aux exercices ne sont pas reliés aux comptes.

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


## Gestion des utilisateurs (Alexandre)

Les utilisateurs créent un compte, se connectent et retrouvent leur score et leur progression. Les comptes sont sauvegardés en JSON (par défaut dans `~/.java-learning/utilisateurs.json`), les mots de passe sont hachés.

- `Utilisateur` : un compte : son pseudo, son mot de passe (haché), son score, ses questions réussies
- `GestionnaireUtilisateurs` : inscription, connexion, déconnexion, enregistrement des réussites
- `UtilisateurRepository` et `JsonUtilisateurRepository` : sauvegarde des comptes
- `MotDePasseHasher` : hachage et vérification des mots de passe
- `AuthentificationException` : erreur de connexion ou d'inscription
- `SessionListener` : prévient les écouteurs quand l'utilisateur connecté change
- `ProgressionService` : calcule les niveaux terminés et débloqués
- `ConnexionView`, `InscriptionView`, `ProfilView` : les écrans
- `UtilisateurController` et `ProfilController` : réagissent aux boutons et mettent le profil à jour
- `EnregistreurResultats` : enregistre dans le compte les questions réussies dans les exercices

Points : ils ne sont gagnés qu'à la première réussite d'une question. Un niveau est terminé à partir de 60 % de questions réussies, et débloqué quand le niveau précédent est terminé.

![Diagramme de classes Utilisateurs Modèle](uml_utilisateurs_modele.png)
![Diagramme de classes Utilisateurs Service](uml_utilisateurs_service.png)
![Diagramme de classes Utilisateurs Vue](uml_utilisateurs_vue.png)
![Diagramme de classes Utilisateurs Contrôleur](uml_utilisateurs_controleur.png)
