# Evolution (branche `tgv`)

Plugin **Paper** (Minecraft 1.21) écrit en **Java** pour un événement Minecraft sur serveur : des joueurs répartis en **civilisations** font progresser un **arbre de technologies**, avec un système de **vies** et un **chat vocal de proximité géré via Discord**.

> **Statut : prototype avancé, pas un produit fini.** Cette branche prolonge la base de la branche `main` (base de données + socket) avec de vrais mécanismes de jeu. Elle contient aussi une bonne part de dette technique, que je détaille honnêtement plus bas.

---

## Ce que fait le plugin

### Civilisations et joueurs
- Les civilisations et les joueurs sont gérés **en jeu par des commandes d'administration** (plus de données de test écrites en dur).
- Chaque joueur est lié à un **compte Discord** et à une **civilisation**. Un joueur non enregistré est **expulsé** à la connexion.

| Commande | Rôle |
|---|---|
| `/civilisation create <nom>` / `delete <nom>` / `list` | Gérer les civilisations |
| `/player create <pseudo> <discordId> <civilisation>` / `delete <pseudo>` / `list` | Enregistrer un joueur et le rattacher à une civilisation |
| `/research` | Ouvrir l'interface de recherche (joueurs uniquement) |

### Arbre de technologies piloté par des fichiers JSON
Les technologies ne sont plus en base : elles sont **décrites dans des fichiers JSON** (dossier `plugins/Evolution/techsFolder/`) chargés au démarrage avec **Gson**. Une technologie a un nom, une description, une icône (un `Material` Minecraft), une durée de recherche en minutes, des **prérequis**, des **restrictions** et des récompenses.

Exemple de fichier (`agriculture.json`, le nom du fichier doit correspondre au champ `name`) :

```json
{
  "name": "agriculture",
  "displayName": "Agriculture",
  "description": "Débloque la récolte du blé",
  "material": "WHEAT",
  "researchTime": 30,
  "requisites": [
    { "type": "tech", "techName": "outils" }
  ],
  "restrictions": [
    { "type": "block", "block": "WHEAT" }
  ],
  "rewards": []
}
```

- **Prérequis** (`Requisite`) : seul le type `tech` existe (avoir déjà débloqué une autre technologie).
- **Restrictions** (`Restriction`) : tant qu'une civilisation n'a pas débloqué la technologie, une restriction s'applique. Seul le type `block` existe : il **empêche de casser un type de bloc**.
- **Récompenses** (`Reward`) : la classe existe mais n'est pas encore implémentée.

> Les listes `requisites` et `restrictions` doivent être présentes dans le JSON (même vides) : si elles manquent, une erreur apparaît plus tard, à l'ouverture de l'interface de recherche ou à la casse d'un bloc.

### Recherche
- `/research` ouvre une **interface en coffre (GUI)** listant les technologies que la civilisation peut rechercher (non débloquées et dont les prérequis sont remplis).
- Cliquer sur une technologie lance la recherche. Une tâche planifiée **décrémente le temps restant chaque minute** ; à zéro, la technologie est débloquée pour toute la civilisation.
- Le temps restant est stocké en base : la recherche **survit au redémarrage** du serveur.

### Scoreboard par civilisation
Chaque civilisation a un **scoreboard** (titre en MiniMessage) affichant son nom, la technologie en cours de recherche et le temps restant.

### Système de vies
- Un joueur démarre avec **2 vies**.
- Mort « naturelle » : −1 vie. Mort causée par un autre joueur : élimination immédiate.
- À 0 vie : l'inventaire est lâché au sol, le joueur est supprimé de la base et expulsé.

### Lien avec le programme vocal Discord
Comme sur `main`, le plugin joue le rôle de passerelle vers un programme externe (`MC-DS-VC`, hors de ce dépôt) qui gère le **bot Discord** et l'**algorithme de chat vocal de proximité**.

```
┌──────────────────────┐   TCP 127.0.0.1:54000   ┌──────────────────────────┐
│  Serveur Paper       │ ──────────────────────▶ │  MC-DS-VC (autre projet) │
│  + plugin Evolution  │   positions des joueurs │  bot Discord + algo vocal│
│  + base SQLite       │                         └──────────────────────────┘
└──────────────────────┘
```

Le plugin se connecte au programme en tant que **client TCP** et envoie, **chaque seconde**, une ligne de texte :

```
UPDATE_POSITIONS <discordId> <monde> <x> <y> <z>;<discordId> <monde> <x> <y> <z>;...
```

Par rapport à `main`, la connexion est maintenant **détectée comme rompue et réétablie automatiquement**.

## Structure du code

```
src/main/java/fr/pegus/
├── Main.java                    # Point d'entrée : câblage des managers
├── commands/                    # Commandes (civilisation, player, research)
├── database/                    # Pour chaque table : Entity + Migration + Repository + services/
│   ├── civilisation/
│   ├── civilisationtech/        # Technologies débloquées par civilisation
│   ├── civilisationresearch/    # Recherche en cours par civilisation
│   └── player/
├── tech/                        # Modèle des technologies
│   ├── Tech.java, TechManager.java, Reward.java
│   ├── requisite/               # Requisite (abstraite) → TechRequisite
│   ├── restriction/             # Restriction (abstraite) → BlockRestriction
│   └── researchgui/             # Interface de recherche
├── gson/                        # Désérialisation polymorphe des prérequis/restrictions
├── listeners/                   # Connexion, mort, clics GUI, casse de blocs
├── runtime/                     # Tâches planifiées : MCDSVC (socket), ResearchRuntime
├── scoreboard/                  # Scoreboards par civilisation
└── utils/                       # Outils divers + mini-framework de GUI (Gui, GuiButton, GuiManager)
```

## Base de données (SQLite)

| Table | Colonnes principales |
|---|---|
| `civilisation` | `id`, `name` (unique) |
| `player` | `uuid` (clé), `discord_id` (unique), `civilisation_id`, `life_count` |
| `civilisation_tech` | (`civilisation_id`, `tech_path`), `unlocked` |
| `civilisation_research` | `civilisation_id` (clé), `tech_path`, `remaining_minutes` |

Le fichier est créé automatiquement dans `./databases/database.db`. Les tables sont créées au démarrage par un système de **migrations**, et chaque table a son **repository** (requêtes préparées) et une couche de **services**.

## Technologies

- Java (JDK 21 recommandé : c'est ce que demande Paper 1.21 ; le `pom.xml` cible le bytecode Java 17)
- [Paper API](https://papermc.io/) 1.21.9
- SQLite via [`sqlite-jdbc`](https://github.com/xerial/sqlite-jdbc) 3.50.3.0
- [Gson](https://github.com/google/gson) 2.13.2
- Maven

## Compiler et tester

```bash
mvn package
```

Le jar est généré dans `target/`. Pour ce petit projet, **le dossier `target/` est volontairement versionné** : je récupère ainsi le plugin compilé sans mettre en place d'intégration continue, et je teste en lançant moi-même le serveur.

1. Copier `target/evolution-1.0-SNAPSHOT.jar` dans le dossier `plugins/` d'un serveur Paper 1.21.
2. Lancer le serveur une première fois (création de la base et du dossier `techsFolder`).
3. Ajouter des fichiers JSON de technologies dans `plugins/Evolution/techsFolder/`, puis redémarrer.
4. Créer les civilisations et enregistrer les joueurs avec les commandes ci-dessus.
5. (Optionnel) Lancer un programme qui écoute sur le port `54000` pour recevoir les positions.

> Créer une civilisation génère ses lignes de technologies à partir des fichiers présents **à ce moment-là**. Il faut donc déposer les JSON **avant** de créer les civilisations.

## Ce que ce projet m'a permis de pratiquer

- **JDBC et SQLite** : requêtes préparées, clés étrangères, migrations, pattern *Repository*, couche de services.
- **Sockets TCP** : client avec protocole texte, gestion d'une connexion qui se coupe.
- **Plugin Paper** : événements, commandes, tâches planifiées, scoreboards, interfaces en inventaire.
- **Polymorphisme et JSON** : classes abstraites (`Requisite`, `Restriction`) instanciées dynamiquement selon un champ `type` grâce à des désérialiseurs Gson personnalisés. C'est la partie dont je suis le plus satisfait : ajouter un nouveau type de restriction ne demande pas de toucher au reste.
- **Conception d'un mini-framework de GUI** (`Gui`, `GuiButton`, `GuiManager`) réutilisable pour d'autres menus.

## Limites connues (et pistes d'amélioration)

Le projet a gagné beaucoup de fonctionnalités, et avec elles de la dette technique. Voici ce que je corrigerais en priorité.

**Performances**
- **Tout se fait sur le thread principal du serveur** (requêtes SQL, envoi sur le socket, appel HTTP vers l'API Mojang), sans aucune exécution asynchrone.
- **Beaucoup trop de requêtes SQL** : chaque service fait une requête `exists` puis une requête `find`, soit deux accès au lieu d'un. Casser un seul bloc déclenche au moins quatre requêtes, et chaque seconde le plugin interroge la base pour chaque joueur connecté. Un **cache en mémoire** s'impose.

**Base de données et architecture**
- Les `Database`, repositories et services reposent sur un **singleton et des méthodes statiques** : couplage fort, tests impossibles. Les repositories sont recréés à chaque appel de service, sauf dans deux services où ils sont des champs statiques : le style n'est pas homogène.
- Les clés étrangères (`ON DELETE CASCADE`) ne sont **pas activées explicitement** dans la connexion SQLite ; je ne peux pas garantir que les suppressions en cascade fonctionnent.
- Les repositories répètent beaucoup de code. Une interface ou une classe générique éviterait cette duplication.
- Pas de `onDisable` : ni la connexion à la base ni le socket ne sont fermés proprement.

**Gestion des technologies**
- L'identifiant d'une technologie est son **nom de fichier** : le suffixe `".json"` est concaténé ou retiré à la main à plusieurs endroits (un bug d'affichage est d'ailleurs venu de là). Renommer un fichier casse les données existantes.
- Les JSON ne sont lus **qu'au démarrage** (pas de rechargement) et ne sont **pas validés** (une liste manquante ne provoque une erreur que bien après le chargement).
- Les technologies ajoutées après la création d'une civilisation **ne lui sont pas rattachées**.
- Changer de recherche en cours **fait perdre la progression** de la précédente.
- Les récompenses ne sont pas implémentées, et les restrictions ne couvrent que la casse de blocs.

**Qualité du code**
- Gestion d'erreurs minimale : beaucoup de `catch` qui affichent seulement un message, et des exceptions possibles non rattrapées dans certains listeners.
- Récupération de l'UUID d'un joueur via l'**API Mojang avec un parsing JSON écrit à la main** (alors que Gson est déjà là), qui peut renvoyer `null` et provoquer une erreur dans les commandes.
- Les commandes sont des **classes statiques** avec des messages en dur, sans autocomplétion.
- Le `GuiManager` ne retire jamais les interfaces qu'il a mémorisées (fuite mémoire lente).
- Le port du socket et l'adresse sont **en dur** au lieu d'être dans un fichier de configuration.
- Aucun test automatisé.

**Pistes pour la suite** : cache en mémoire et accès base en asynchrone, suppression du singleton au profit de l'injection de dépendances, repository générique, identifiants de technologies indépendants des noms de fichiers, `config.yml` (port, vies de départ, messages), protocole socket plus robuste (JSON), tests unitaires de la logique métier.

## Auteurs

Voir `plugin.yml`.
