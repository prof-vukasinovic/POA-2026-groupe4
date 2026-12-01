# Architecture - Module Interface générale (Taha)

Projet **Java Learning** - Groupe 4. Application Java Swing en architecture **MVC**, gérée avec Maven.

## Structure du projet

```
java-learning/
|-- pom.xml                          Configuration Maven (Java 17, gson)
`-- src/main/
    |-- java/com/javalearning/
    |   |-- Main.java                Point d'entrée : lance la fenêtre
    |   |-- model/                   M : données et règles (Question, Niveau, Utilisateur...)
    |   |-- view/                    V : fenêtre et pages (module Interface générale)
    |   |   |-- MainFrame.java       Fenêtre unique (JFrame) avec CardLayout
    |   |   |-- Pages.java           Noms des pages (constantes partagées)
    |   |   |-- AccueilPanel.java    Page d'accueil
    |   |   |-- MenuPrincipalPanel.java  Menu principal
    |   |   |-- ParcoursPanel.java   Liste des 6 niveaux
    |   |   |-- ClassementPanel.java Classement local (JTable)
    |   |   `-- PlaceholderPanel.java Page provisoire pour les modules des autres
    |   `-- controller/              C : logique entre la vue et le modèle
    `-- resources/niveaux/           Questions au format JSON
```

## Principe de navigation

- Une **seule fenêtre** (`MainFrame`) contient toutes les pages sous forme de `JPanel`.
- Un `CardLayout` n'affiche qu'une page à la fois.
- Pour changer de page : `frame.showPage(Pages.NOM_DE_LA_PAGE)`.
- Pour brancher une nouvelle page : `frame.addPage(Pages.NOM, new MaPage(frame))`.

Les pages des autres modules (connexion, inscription, profil, QCM, textes à trous) sont pour l'instant des `PlaceholderPanel`, remplacés à l'intégration.

## Diagramme de classes

```mermaid
classDiagram
    class Main { +main(args)$ void }
    class MainFrame {
        <<JFrame>>
        -CardLayout cardLayout
        -JPanel container
        +addPage(name, panel) void
        +showPage(name) void
    }
    class Pages { <<final>> }
    class AccueilPanel { <<JPanel>> }
    class MenuPrincipalPanel { <<JPanel>> }
    class ParcoursPanel { <<JPanel>> }
    class ClassementPanel {
        <<JPanel>>
        +rafraichir(entrees) void
    }
    class Entree { <<record>> }
    class PlaceholderPanel { <<JPanel>> }
    class ProgressionService { <<Alexandre>> }
    class Utilisateur { <<Alexandre>> }
    class Niveau { <<Rama>> }

    Main --> MainFrame
    MainFrame *-- AccueilPanel
    MainFrame *-- MenuPrincipalPanel
    MainFrame *-- ParcoursPanel
    MainFrame *-- ClassementPanel
    MainFrame *-- PlaceholderPanel
    MainFrame ..> Pages
    ClassementPanel *-- Entree
    MenuPrincipalPanel ..> Utilisateur
    MenuPrincipalPanel ..> ProgressionService
    ParcoursPanel ..> Niveau
    ParcoursPanel ..> ProgressionService
    ClassementPanel ..> ProgressionService
```

## Ce qui est fait

- Squelette Maven/MVC (#28)
- Fenêtre principale `MainFrame` (#30)
- Page d'accueil (#31)
- Navigation avec CardLayout (#32)
- Menu principal, parcours des 6 niveaux et classement : versions de base avec données de test (#33, #37)
- Diagramme UML du module (#29)

## Ce qu'il reste à brancher avec les autres modules

- Utilisateur connecté, score et niveaux débloqués (Alexandre)
- Vues QCM (Ilham) et textes à trous (Rama)
- Vrais niveaux (Rama) et vrais scores pour le classement
