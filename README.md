# ⚔️ EPSI Quest : L'Éveil d'Hysterium — Proj'RPG Java Quest

> RPG narratif en console développé en Java, avec tests unitaires JUnit 5.
> Projet de fin de module Java — BTS SIO SLAM, EPSI Montpellier.

**Auteurs :** Marylou Dumas — Mylo Wierez

**Dépôt Git :** [lien]

**Date de rendu :** mars

---

## 📖 Résumé de l'aventure

**Thème / univers :** l'EPSI transformée en donjon. Le joueur monte d'étage en étage pour affronter les boss de l'informatique.

**Synopsis :**
À la veille des examens de fin d'année, une mise à jour serveur tourne au désastre : le campus de l'EPSI Montpellier bascule dans une faille numérique et se transforme en un donjon impitoyable, corrompant l'ensemble du campus et piégeant ses occupants à l'intérieur.

Vous incarnez un jeune aventurier du numérique (développeur, technicien réseau ou simple survivant sans spécialité) bien décidé à libérer l'école. Armé de vos connaissances, de périphériques de stockage et de l'aide des plus grandes intelligences artificielles, vous devrez gravir les étages du bâtiment, survivre aux gardiens des bases de données et de l'infrastructure, et vaincre **Hysterium**, l'entité chaotique retranchée au dernier étage qui menace de supprimer votre dossier scolaire.

**Objectif du joueur :** vaincre le boss final, après avoir battu les boss des étages 0 et 1.

**Fins possibles :**
- 🏆 **Victoire :** Hysterium est vaincu, le serveur central redémarre et le campus retrouve son apparence normale. Vous décrochez votre diplôme et votre passage en année supérieure.
- 💀 **Défaite :** vos PV tombent à zéro. Vous êtes aspiré dans une boucle infinie et condamné à redoubler votre module pour l'éternité (écran Game Over).

---

## 🗺️ Le parcours (lieux / étapes)

L'aventure se déroule à l'EPSI, avec un système d'étages et de boutiques.

| # | Lieu | Ambiance / description | Événement | Ennemi | Récompense |
|---|------|------------------------|-----------|--------|------------|
| 1 | Étage 0 | Le hall d'accueil, néons qui clignotent et tables de données qui flottent dans l'air | Dialogue d'introduction, choix du personnage, premier combat | Boss 1 : SQL et NoSQL | 100 pièces (50 par miniBoss) + 1 relique |
| 2 | Étage 1 | La salle des serveurs, baies en surchauffe et conteneurs qui fuient | Choix : boutique ou montée d'étage, puis combat | Boss 2 : VMware et Docker | 100 pièces (50 par miniBoss) + 1 relique |
| 3 | Étage 2 | Le dernier étage, cœur du serveur central corrompu | Accès bloqué tant que les Boss 1 et 2 ne sont pas vaincus | Boss final : Hysterium | Fin du jeu 🏆 |

### 🛒 Boutiques

| Boutique | Lieu | Contenu |
|----------|------|---------|
| Boutique d'items | Cafétéria | Petit soin, gros soin, boost d'attaque |
| Boutique d'équipement | MyDil | Échanger les pièces et reliques gagnées en combat contre un équipement |

### 🔀 Choix du joueur et conséquences

| Lieu | Choix proposés | Conséquence |
|------|----------------|-------------|
| Début de partie | Choisir un personnage parmi 3 | Détermine les PV, les attaques et les bonus / malus contre les boss |
| Chaque tour de combat | Item (facultatif) + Attaque 1 / Attaque 2 | Victoire du combat (passage à l'étage suivant) ou défaite |
| Entre deux étages | Aller en boutique ou monter d'étage | Renforcer son héros et son inventaire, ou continuer l'aventure |

---

## 🧙 Personnage

Le joueur choisit un personnage parmi 3 et possède **deux attaques différentes** : une attaque classique (cible unique) et un splash damage (tous les ennemis).

| Caractéristique | Valeur initiale |
|-----------------|-----------------|
| Nom | saisi par le joueur |
| PV max | selon le personnage |
| PV de départ | = PV max |
| Attaque 1 (classique) | selon le personnage |
| Attaque 2 (splash damage) | selon le personnage |
| Items de départ | 0 |
| Pièces / reliques de départ | 0 / 0 (`pas_bts` : 30 pièces / 0 relique) |

### Les 3 personnages

| Personnage | Profil | PV | Attaque 1 (cible unique) | Dégâts | Attaque 2 (tous les ennemis) | Dégâts / ennemi |
|------------|--------|:--:|--------------------------|:------:|------------------------------|:---------------:|
| Perso 1 | `bts_dev` | 150 | Syntax Error | 30 | Boucle Infinie | 18 |
| Perso 2 | `bts_reseau` | 150 | Coupure de switch | 30 | `rm -rf /*` | 18 |
| Perso 3 | `pas_bts` | 100 | Lancer de clé USB | 25 | Cri de panique | 15 |

> 🔥 **Le `pas_bts` est le niveau hard du jeu :** peu de PV, des attaques faibles et aucun bonus de profil. Il reçoit seulement **30 pièces de départ** en coup de pouce, et ne peut battre Hysterium qu'avec une stratégie de boutique précise (voir « Économie et PV »).

---

## 👹 Ennemis

Chaque ennemi ne possède **qu'une seule attaque**. À chaque tour, l'ennemi qui attaque est choisi au hasard parmi les ennemis vivants.

| Ennemi | PV | Attaque | Dégâts | Lieu | Particularité | Gain (en cas de victoire) |
|--------|:--:|---------|:------:|------|---------------|---------------------------|
| SQL (miniBoss) | 100 | Injection Fatale | 8 | Étage 0 | Dev : dégâts infligés ×2 / Infra : dégâts reçus ×1.5 | 50 pièces |
| NoSQL (miniBoss) | 80 | Timeout Cluster | 6 | Étage 0 | idem | 50 pièces |
| VMware (miniBoss) | 120 | Surcharge RAM | 9 | Étage 1 | Infra : dégâts infligés ×2 / Dev : dégâts reçus ×1.5 | 50 pièces |
| Docker (miniBoss) | 100 | Fuite de Conteneur | 7 | Étage 1 | idem | 50 pièces |
| **Hysterium** (boss final) | 300 | Incision zéro-day | 22 | Étage 2 | Inaccessible tant que les Boss 1 et 2 ne sont pas vaincus. Aucun bonus / malus de profil | Victoire du jeu 🏆 |

🎁 **Bonus de duo :** 1 relique est gagnée quand les **deux** miniBoss d'un même étage sont vaincus.

---

## ⚙️ Règles du jeu

### Combat (tour par tour)

- À chaque tour, le joueur peut **utiliser un item** (cela ne consomme pas son tour), puis choisir entre ses deux attaques :
  - **Attaque 1** : le joueur choisit l'ennemi visé.
  - **Attaque 2** : touche tous les ennemis vivants (splash damage), avec des dégâts plus faibles par cible.
- Un seul ennemi attaque ensuite, tiré au hasard parmi les ennemis vivants.
- Les PV ne descendent jamais sous 0.
- Fin du combat : dès que le héros ou tous les ennemis sont à 0 PV.

### 🧮 Formules de dégâts

```
dégâts infligés = ⌊ attaque × bonus profil × équipement × USB Killer ⌋
dégâts reçus    = ⌊ attaque de l'ennemi × malus profil ⌋
PV max          = ⌊ PV de base × équipement ⌋
```

Tous les arrondis se font **à l'entier inférieur**, une seule fois, à la fin du calcul.

### Bonus / malus selon le profil

| Combat | `bts_dev` | `bts_reseau` | `pas_bts` |
|--------|-----------|--------------|-----------|
| Étage 0 (SQL, NoSQL) | dégâts infligés **×2** | dégâts reçus **×1.5** | aucun |
| Étage 1 (VMware, Docker) | dégâts reçus **×1.5** | dégâts infligés **×2** | aucun |
| Étage 2 (Hysterium) | aucun | aucun | aucun |

### Dégâts infligés par le joueur (sans équipement ni USB Killer)

| Personnage | Attaque | Étage 0 | Étage 1 | Étage 2 |
|------------|---------|:-------:|:-------:|:-------:|
| `bts_dev` | Syntax Error (1 cible) | **60** | 30 | 30 |
| `bts_dev` | Boucle Infinie (par ennemi) | **36** | 18 | 18 |
| `bts_reseau` | Coupure de switch (1 cible) | 30 | **60** | 30 |
| `bts_reseau` | `rm -rf /*` (par ennemi) | 18 | **36** | 18 |
| `pas_bts` | Lancer de clé USB (1 cible) | 25 | 25 | 25 |
| `pas_bts` | Cri de panique (par ennemi) | 15 | 15 | 15 |

### Dégâts reçus par le joueur (par attaque ennemie)

| Ennemi | Attaque | `bts_dev` | `bts_reseau` | `pas_bts` |
|--------|---------|:---------:|:------------:|:---------:|
| SQL | Injection Fatale | 8 | **12** | 8 |
| NoSQL | Timeout Cluster | 6 | **9** | 6 |
| VMware | Surcharge RAM | **13** | 9 | 9 |
| Docker | Fuite de Conteneur | **10** | 7 | 7 |
| Hysterium | Incision zéro-day | 22 | 22 | 22 |


### 🎒 Inventaire / items

| Item | Effet | Limite | Prix |
|------|-------|:------:|:----:|
| Clé USB | Restaure 25 PV | Jusqu'à 3 | 50 pièces |
| Disque Dur | Restaure 100 PV | 1 seul | 150 pièces |
| USB Killer | Attaque ×2 (sur 1 tour) | 1 seul | 100 pièces |

- Utiliser un item retire 1 unité du stock.
- Les PV ne dépassent jamais le maximum.
- Utilisation impossible si le stock est à 0 ; le stock n'est jamais négatif.
- L'USB Killer se cumule avec l'équipement (ex. : `bts_dev` + Claude + USB Killer = 120 dégâts avec l'Attaque 1).

### 🤖 Équipement (non cumulable : un seul équipé à la fois)

| Équipement | Effet | Prix |
|------------|-------|------|
| ChatGPT | ×1.25 sur les dégâts et les PV max | 25 pièces + 1 relique |
| Gemini | ×1.70 sur les dégâts et les PV max | 30 pièces + 1 relique |
| Claude | ×2 sur les dégâts et les PV max | 50 pièces + 2 reliques |

- Acheter un équipement remplace l'ancien : les valeurs sont recalculées à partir des stats de base.
- Les PV actuels sont multipliés dans la même proportion que les PV max (un héros à 50 % de PV reste à 50 %).

**Stats avec équipement (PV max / Attaque 1 / Attaque 2) :**

| Personnage | Sans | ChatGPT ×1.25 | Gemini ×1.70 | Claude ×2 |
|------------|:----:|:-------------:|:------------:|:---------:|
| `bts_dev` et `bts_reseau` | 150 / 30 / 18 | 187 / 37 / 22 | 255 / 51 / 30 | 300 / 60 / 36 |
| `pas_bts` | 100 / 25 / 15 | 125 / 31 / 18 | 170 / 42 / 25 | 200 / 50 / 30 |

### 💰 Économie et PV

- Le joueur commence sans pièce ni relique, sauf `pas_bts` qui reçoit **30 pièces** de départ, utilisables à la première boutique. Il peut en gagner au maximum **200 pièces et 2 reliques** en combattant (230 pièces au total pour `pas_bts`).
- Les PV sont **conservés d'un étage à l'autre** : il n'y a pas de soin gratuit, il faut passer par la boutique.
- Il faut choisir où dépenser les reliques : quatre stratégies ont été validées, deux pour `bts_dev` / `bts_reseau` et deux pour `pas_bts`.

| Stratégie | Pour qui | Achats | Résultat |
|-----------|----------|--------|----------|
| 🛡️ Prudente | `bts_dev`, `bts_reseau` | Étage 0 : Gemini (30 p + 1 rel.) + Clé USB (50 p). Étage 1 : USB Killer (100 p) | ×1.70 dès l'étage 1, plus sûr (surtout pour `bts_dev`, faible à l'étage 1) |
| ⚡ Ambitieuse | `bts_dev`, `bts_reseau` | Étage 0 : Clé USB (50 p). Étage 1 : Claude (50 p + 2 rel.) + USB Killer (100 p) | ×2 contre Hysterium, mais l'étage 1 se joue sans équipement |
| 🔥 Hard n°1 : Gemini + Disque Dur | `pas_bts` | Étage 0 : Gemini (30 p + 1 rel.) + Clé USB (50 p), on garde les 50 pièces restantes. Étage 1 : Disque Dur (150 p) | ×1.70 dès l'étage 1 (170 PV max), puis presque tous les PV récupérés avant Hysterium. La plus confortable des deux |
| 🔥 Hard n°2 : Claude | `pas_bts` | Étage 0 : 2 Clés USB (100 p). Étage 1 : Claude (50 p + 2 rel.) + 1 Clé USB (50 p) | Étage 1 sans équipement (les 2 Clés USB servent à survivre), puis ×2 contre Hysterium (200 PV max, 50 de dégâts par coup). La plus risquée des deux |

> 🎯 **Tactique conseillée :** contre un duo, utiliser l'Attaque 2 tant que les deux ennemis sont en vie, puis l'Attaque 1 sur le dernier. Les soins ne coûtent pas le tour : les utiliser dès que les PV manquants sont au moins égaux à l'effet de l'item.

> ⚖️ **Équilibrage :** ces valeurs ont été validées par simulation de combats. Avec Prudente ou Ambitieuse, `bts_dev` et `bts_reseau` battent Hysterium avec environ 35 à 50 % de PV restants. `pas_bts` ne gagne qu'avec l'une des deux stratégies Hard, avec environ 20 % de PV restants pour Hard n°1 et seulement 7 % pour Hard n°2 : Prudente et Ambitieuse ne lui suffisent pas. Sans passage en boutique, le boss final est imbattable, et ChatGPT seul (×1.25) ne suffit pas.

### Gestion des erreurs

- Choix invalide dans un menu : message d'erreur, le jeu continue.
- Achat impossible (pièces ou reliques insuffisantes, limite de stock atteinte) : message explicatif, aucun achat n'est effectué.

---
## Déroulement d'une partie 
```
DÉMARRAGE
  ├─ Texte d'intro
  ├─ Saisie du nom
  └─ Choix du perso (1 bts_dev / 2 bts_reseau / 3 pas_bts)
       └─ choix invalide → erreur, on redemande

ÉTAGE 0 : Hall d'accueil
  ├─ Texte d'ambiance
  ├─ COMBAT : SQL + NoSQL
  │    ├─ défaite → GAME OVER
  │    └─ victoire → +100 pièces, +1 relique
  └─ Menu : 1 Boutique / 2 Monter à l'étage 1
       └─ (boutique, puis retour à ce menu)

ÉTAGE 1 : Salle des serveurs
  ├─ Texte d'ambiance
  ├─ COMBAT : VMware + Docker
  │    ├─ défaite → GAME OVER
  │    └─ victoire → +100 pièces, +1 relique
  └─ Menu : 1 Boutique / 2 Monter à l'étage 2
       └─ (boutique, puis retour à ce menu)

ÉTAGE 2 : Cœur du serveur
  ├─ Accès bloqué si Boss 1 et 2 non vaincus
  ├─ Dialogue d'Hysterium
  └─ COMBAT : Hysterium
       ├─ victoire → écran VICTOIRE
       └─ défaite → GAME OVER


COMBAT (à chaque tour)
  1. Afficher PV héros / PV ennemis vivants
  2. Item ? (facultatif, ne consomme pas le tour)
       Clé USB / Disque Dur / USB Killer / Annuler
       stock à 0 → erreur
  3. Attaque : 1 (cible unique) / 2 (tous les ennemis)
       si 1 → choisir l'ennemi
  4. Tous les ennemis à 0 PV ? → victoire du combat
  5. Un ennemi vivant, tiré au hasard, attaque
  6. PV héros à 0 ? → défaite du combat
  7. Sinon, tour suivant


BOUTIQUE
  Menu : 1 Cafétéria / 2 MyDil / 3 Sortir
  ├─ Cafétéria : Clé USB (50 p, max 3) / Disque Dur (150 p, max 1)/ USB Killer (100 p, max 1) / Retour
  └─ MyDil : ChatGPT (25 p + 1 rel.) / Gemini (30 p + 1 rel.)/ Claude (50 p + 2 rel.) / Retour
  Achat impossible → message d'erreur, rien n'est débité
  Un nouvel équipement remplace l'ancien
```

## ✅ Tests unitaires (JUnit 5)

Les règles ci-dessus sont couvertes par des tests :

| Classe de test | Cas vérifiés |
|----------------|--------------|
| [ ] |[ ] |


---

## 📁 Structure du projet

```
epsi-quest/
├── src/
│   ├── Main.java          # point d'entrée, boucle de menu
│   ├── Personnage.java    # PV, attaques, profil du héros
│   ├── Ennemi.java        # miniBoss et boss final
│   ├── Combat.java        # règles de combat et formules de dégâts
│   ├── Inventaire.java    # items et stock
│   ├── Equipement.java    # ChatGPT, Gemini, Claude
│   ├── Boutique.java      # Cafétéria (items) et MyDil (équipement)
│   └── Aventure.java      # étages, boutiques et dialogues
├── test/
│   ├── CombatTest.java
│   ├── InventaireTest.java
│   ├── PersonnageTest.java
│   └── BoutiqueTest.java
├── .gitignore
└── README.md
```

---

_Les statistiques et les stratégies de combat ont été définies par Claude._

Projet réalisé en duo : conception, code Java, tests JUnit, débogage et documentation par **Marylou Dumas** et **Mylo Wierez**.
