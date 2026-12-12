# Evolution

Base d'un plugin **Paper** (Minecraft 1.21) écrit en **Java**, pensé pour un événement Minecraft sur serveur.
Le plugin fait deux choses : il gère une **petite base de données SQLite** (civilisations, joueurs, technologies) et il **transmet en temps réel la position des joueurs** à un programme externe via un **socket TCP**.

> **Statut : base de projet / prototype.** Ce dépôt est un point de départ et un terrain d'expérimentation, pas un produit fini. Je détaille plus bas ce qui fonctionne, ce qui est perfectible, et ce que j'en ai retenu.

---

## Contexte

L'idée de l'événement : des joueurs répartis en **civilisations** qui progressent dans un arbre de **technologies**, avec un **chat vocal de proximité géré via Discord**.

Le plugin joue le rôle de passerelle : il connaît le lien entre un joueur Minecraft (son UUID) et son compte Discord, et il envoie ces informations avec les coordonnées du joueur à un second programme (`MC-DS-VC`, hors de ce dépôt). Ce programme gère le bot Discord et l'algorithme qui décide qui entend qui.

```
┌──────────────────────┐   TCP 127.0.0.1:54000   ┌──────────────────────────┐
│  Serveur Paper       │ ──────────────────────▶ │  MC-DS-VC (autre projet) │
│  + plugin Evolution  │   positions des joueurs │  bot Discord + algo vocal│
│  + base SQLite       │                         └──────────────────────────┘
└──────────────────────┘
```

## Ce que contient le projet

### 1. Une base de données SQLite

- Connexion unique via `sqlite-jdbc`, fichier créé automatiquement dans `./databases/database.db`.
- Un système de **migrations** (une classe par table, exécutées au démarrage du plugin).
- Un **repository** par table pour les opérations CRUD, avec des requêtes préparées (`PreparedStatement`).

Schéma :

| Table | Colonnes principales | Rôle |
|---|---|---|
| `civilisation` | `id`, `name` (unique) | Les civilisations de l'événement |
| `player` | `uuid` (clé), `discord_id` (unique), `civilisation_id` → `civilisation` | Lien joueur Minecraft ↔ compte Discord ↔ civilisation |
| `tech` | `id`, `file_path` (unique) | Les technologies, décrites par un chemin de fichier |
| `civilisation_tech` | (`civilisation_id`, `tech_id`), `unlocked` | Technologies débloquées par civilisation |

> Les tables `tech` et `civilisation_tech` sont créées et disposent de leurs repositories, mais elles ne sont **pas encore utilisées** par le reste du plugin.

### 2. Un lien Minecraft ↔ programme externe (sockets)

La classe `MCDSVC` est une tâche Bukkit exécutée toutes les 40 ticks (≈ 2 secondes) :

1. tant que la connexion n'est pas établie, elle tente de se connecter à `127.0.0.1:54000` ;
2. ensuite, pour chaque joueur en ligne présent en base, elle envoie une ligne de texte.

Format du message (une ligne par envoi, joueurs séparés par `;`) :

```
UPDATE_POSITIONS <discordId> <monde> <x> <y> <z>;<discordId> <monde> <x> <y> <z>;...
```

Les joueurs absents de la base sont ignorés.

## Structure du code

```
src/main/java/fr/pegus/
├── Main.java                  # Point d'entrée du plugin (onEnable) et port du socket
├── database/
│   ├── Database.java          # Connexion SQLite (singleton)
│   ├── Migration.java         # Interface d'une migration
│   ├── MigrationManager.java  # Liste et exécute les migrations
│   ├── civilisation/          # Entity + Migration + Repository
│   ├── player/                # Entity + Migration + Repository + services/
│   ├── tech/                  # Entity + Migration + Repository
│   └── civilisationtech/      # Entity + Migration + Repository
└── runtime/
    ├── TaskManager.java       # Lance les tâches planifiées
    └── MCDSVC.java            # Client socket vers le programme externe
```

## Technologies

- Java (JDK 21 recommandé : c'est ce que demande Paper 1.21 ; le `pom.xml` cible le bytecode Java 17)
- [Paper API](https://papermc.io/) 1.21.9
- SQLite via [`sqlite-jdbc`](https://github.com/xerial/sqlite-jdbc) 3.50.3.0
- Maven

## Compiler et tester

```bash
mvn package
```

Le jar est généré dans `target/`. Pour ce petit projet, **le dossier `target/` est volontairement versionné** : il me permet de récupérer le plugin compilé sans mettre en place d'intégration continue. Je teste en lançant moi-même le serveur.

Pour l'essayer :

1. copier `target/evolution-1.0-SNAPSHOT.jar` dans le dossier `plugins/` d'un serveur Paper 1.21 ;
2. lancer le serveur : la base `databases/database.db` est créée au premier démarrage ;
3. (optionnel) démarrer un programme qui écoute sur le port `54000` pour recevoir les positions. Sans lui, le plugin réessaie simplement de se connecter à chaque cycle.

## Ce que ce projet m'a permis de pratiquer

- **Base de données avec JDBC** : requêtes préparées, clés étrangères, migrations, pattern *Repository*.
- **Sockets TCP** : un premier contact, en jouant le rôle de client avec un protocole texte.
- **Écosystème Minecraft** : plugin Paper, cycle de vie du plugin, tâches planifiées, API joueurs/monde.
- **Maven** : gestion des dépendances et build d'un plugin.

## Limites connues (et pistes d'amélioration)

Ce petit projet est une base, et je suis conscient de ses faiblesses.

**Base de données**
- Trop **statique** : les tables et les données de départ (civilisation et joueurs de test) sont écrites en dur dans les migrations, sans versionnement de schéma.
- Pas **modulable** : chaque repository répète beaucoup de code (requêtes, mapping). Une interface ou une classe générique éviterait cette duplication.
- **Lente** : pour chaque joueur en ligne, une requête SQL est faite à chaque cycle, sur le thread principal du serveur. Un cache en mémoire ou une requête groupée serait préférable.

**Conception orientée objet**
- Usage d'un **singleton statique** (`Database`) et de services statiques (`PlayerGet`) : forte dépendance globale, difficile à tester.
- **Port en constante** dans `Main`, alors qu'il devrait venir d'un fichier de configuration.
- Retours incohérents entre repositories (`Optional` dans l'un, `null` dans les autres) et gestion d'erreurs minimale.
- Aucun tests

**Socket**
- Connexion et écriture faites sur le **thread principal** du serveur, ce qui peut le ralentir.
- **Protocole ad hoc** en texte brut, sans versionnement ni gestion d'erreurs côté échange.
- Pas de fermeture propre du socket à l'arrêt du plugin.

**Pistes pour la suite** : configuration externe (port, chemins), séparation claire domaine / persistance, repository générique, exécution asynchrone, protocole plus robuste (par exemple JSON), tests unitaires.

## Auteurs

Guntzer Vetter Thomas
