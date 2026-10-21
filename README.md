# 📇 AddressApp — JavaFX Address Book

> Application de bureau JavaFX pour la gestion de contacts, construite avec le pattern **MVC** (Model-View-Controller) et une interface moderne en thème sombre.

---

## 📋 Table des matières

- [Aperçu](#-aperçu)
- [Fonctionnalités](#-fonctionnalités)
- [Captures d'écran](#-captures-décran)
- [Technologies utilisées](#-technologies-utilisées)
- [Architecture du projet](#-architecture-du-projet)
- [Prérequis](#-prérequis)
- [Installation & Exécution](#-installation--exécution)
- [Structure du projet](#-structure-du-projet)
- [Auteur](#-auteur)

---

## 🎯 Aperçu

**AddressApp** est une application de bureau développée en **Java 21** avec **JavaFX 21** qui permet de gérer un carnet d'adresses de manière intuitive. L'application utilise l'architecture **MVC**, la sérialisation **XML (JAXB)** pour la persistance des données, et un thème sombre (Dark Theme) moderne inspiré du style Metro de Windows.

---

## ✨ Fonctionnalités

| Fonctionnalité | Description |
|---|---|
| 📄 **Liste des contacts** | Affichage des personnes dans un `TableView` avec nom et prénom |
| ➕ **Ajouter un contact** | Formulaire en dialogue modal pour ajouter une nouvelle personne |
| ✏️ **Modifier un contact** | Édition des informations (nom, prénom, adresse, code postal, ville, date de naissance) |
| 🗑️ **Supprimer un contact** | Suppression d'un contact de la liste |
| 📊 **Statistiques d'anniversaires** | Visualisation graphique (BarChart) de la répartition des anniversaires par mois |
| 💾 **Sauvegarde/Chargement XML** | Persistance des données au format XML via JAXB |
| 📂 **Fichier récent** | Mémorisation du dernier fichier ouvert via les préférences système |
| 🌙 **Thème sombre** | Interface Dark Theme moderne et élégante |
| 📋 **Barre de menus** | Menu Fichier (Nouveau, Ouvrir, Sauvegarder, Sauvegarder sous) et menu Aide |

---

## 🛠️ Technologies utilisées

| Technologie | Version | Rôle |
|---|---|---|
| **Java** | 21 | Langage de programmation |
| **JavaFX** | 21 | Framework d'interface graphique |
| **Maven** | 3.x | Gestionnaire de dépendances et build |
| **FXML** | — | Définition déclarative des vues (XML) |
| **JAXB** | 2.3.1 / 4.0.2 | Sérialisation/désérialisation XML |
| **ControlsFX** | 11.2.1 | Composants UI supplémentaires |
| **BootstrapFX** | 0.4.0 | Styles CSS additionnels |
| **Ikonli** | 12.3.1 | Icônes vectorielles pour JavaFX |
| **JUnit 5** | 5.10.2 | Tests unitaires |

---

## 🏗️ Architecture du projet

L'application suit le pattern **MVC** (Model-View-Controller) :

```
┌─────────────────────────────────────────────────────┐
│                     MainApp                         │
│              (Point d'entrée JavaFX)                │
├─────────────┬──────────────────┬────────────────────┤
│   Model     │     View         │   Controller       │
│             │                  │                     │
│  Person     │ RootLayout.fxml  │ RootLayoutCtrl     │
│  PersonList │ PersonOverview   │ PersonOverviewCtrl  │
│  Wrapper    │ PersonEditDialog │ PersonEditDialogCtrl│
│             │ BirthdayStats    │ BirthdayStatsCtrl   │
├─────────────┴──────────────────┴────────────────────┤
│                     Util                            │
│          DateUtil · LocalDateAdapter                │
└─────────────────────────────────────────────────────┘
```

---

## 📌 Prérequis

- **Java JDK 21** ou supérieur
- **Maven 3.6+**
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code...)

---

## 🚀 Installation & Exécution

### 1. Cloner le dépôt

```bash
git clone https://github.com/Ibrahim-svmb/javaFX_tutorial.git
cd javaFX_tutorial
```

### 2. Compiler le projet

```bash
mvn clean compile
```

### 3. Lancer l'application

```bash
mvn javafx:run
```

> 💡 **Alternative** : Vous pouvez aussi exécuter la classe `MainApp.java` directement depuis votre IDE.

---

## 📁 Structure du projet

```
java-fx_tutorial/
├── pom.xml                          # Configuration Maven & dépendances
├── mvnw / mvnw.cmd                  # Maven Wrapper (Windows/Unix)
├── .gitignore
├── README.md
└── src/
    └── main/
        ├── java/
        │   ├── module-info.java     # Déclaration du module Java
        │   └── runtime/javafx_tutorial/
        │       ├── MainApp.java     # Classe principale (Application)
        │       ├── controller/
        │       │   ├── BirthdayStatisticsController.java
        │       │   ├── PersonEditDialogController.java
        │       │   ├── PersonOverviewController.java
        │       │   └── RootLayoutController.java
        │       ├── model/
        │       │   ├── Person.java              # Modèle de données
        │       │   └── PersonListWrapper.java   # Wrapper JAXB pour la liste
        │       └── util/
        │           ├── DateUtil.java            # Utilitaire de formatage de dates
        │           └── LocalDateAdapter.java    # Adaptateur JAXB pour LocalDate
        └── resources/
            ├── DarkTheme.css                    # Thème sombre (style Metro)
            └── runtime/javafx_tutorial/view/
                ├── RootLayout.fxml              # Layout principal (BorderPane + MenuBar)
                ├── PersonOverview.fxml           # Vue liste + détails des contacts
                ├── PersonEditDialog.fxml         # Formulaire d'édition (dialogue modal)
                └── BirthdayStatistics.fxml       # Graphique des anniversaires
```

---

## 📝 Modèle de données — `Person`

Chaque contact possède les attributs suivants :

| Attribut | Type | Description |
|---|---|---|
| `firstName` | `StringProperty` | Prénom |
| `lastName` | `StringProperty` | Nom de famille |
| `street` | `StringProperty` | Rue |
| `postalCode` | `IntegerProperty` | Code postal |
| `city` | `StringProperty` | Ville |
| `birthday` | `ObjectProperty<LocalDate>` | Date de naissance |

> Les `Property` JavaFX permettent le **data binding** bidirectionnel entre le modèle et l'interface graphique.

---

## 🎨 Thème sombre

L'application utilise un thème sombre personnalisé (`DarkTheme.css`) inspiré du style **Metro / Windows 8**, avec :

- Fond sombre (`#1d1d1d`)
- Texte blanc avec opacité modulée
- Boutons style Metro avec effets `hover` et `pressed`
- `TableView` personnalisée avec bordures transparentes
- Police **Segoe UI** pour une apparence native Windows

---

## 👤 Auteur

**Papa Ibrahima SAMB**

- 🎓 Étudiant en Master Informatique
- 📧 GitHub : [@Ibrahim-svmb](https://github.com/Ibrahim-svmb)

---

## 📄 Licence

Ce projet est réalisé dans le cadre d'un tutoriel JavaFX à des fins éducatives.

---
