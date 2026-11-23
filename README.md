# ⚔️ [Titre du jeu] — Proj'RPG Java Quest

> RPG narratif en console développé en Java, avec tests unitaires JUnit 5.
> Projet de fin de module — BTS SIO SLAM, EPSI Montpellier.

**Auteurs :** Marylou Dumas — Mylo Wierez

**Dépôt Git :** [lien]

**Date de rendu :** [date]

## 📖 Résumé de l'aventure

**Thème / univers :** L'EPSI transformée en donjon : le joueur monte d'étage en étage pour affronter les boss de l'informatique.

**Synopsis :**
[Qui est le héros ? Quelle est sa mission ? Pourquoi l'école est-elle devenue un donjon ?]


**Objectif du joueur :** Vaincre le boss final, après avoir battu les boss des étages 0 et 1.

**Fins possibles :**
- 🏆 Victoire : 
- 💀 Défaite : 

## 🗺️ Le parcours (lieux / étapes)

L'aventure se déroule à l'EPSI, avec un système d'étages et de boutiques.

| # | Lieu | Ambiance / description | Événement | Ennemi | Récompense |
|---|------|------------------------|-----------|--------|------------|
| 1 | Étage 0 | [...] | [dialogue, choix…] | Boss 1 (SQL et NoSQL) | [...] |
| 2 | Étage 1 | [...] | [...] | Boss 2 (VMware et Docker) | [...] |
| 3 | Étage 2 | [...] | Accès bloqué tant que le Boss 1 et le Boss 2 ne sont pas vaincus | Boss final : Hysterium | Fin du jeu |

### Boutiques

| Boutique | Lieu | Contenu |
|----------|------|---------|
| Boutique d'items | Cafétéria | Petit soin, gros soin, boost d'attaque |
| Boutique d'équipement | MyDil | Vendre ou échanger les récompenses des combats contre des équipements |

### Choix du joueur et conséquences

| Lieu | Choix proposés | Conséquence |
|------|----------------|-------------|
| Début de partie | Choisir un personnage parmi 3 | Détermine les PV, les attaques et les bonus / malus contre les boss |
| Chaque tour de combat | Attaque 1 / Attaque 2 / Item | [...] |
| Entre deux étages | Aller en boutique ou monter d'étage | [...] |

## 🧙 Personnage

Le joueur choisit un personnage parmi 3 et possède **deux attaques différentes** : une attaque classique (cible unique) et un splash damage (tous les ennemis).

| Caractéristique | Valeur initiale |
|-----------------|-----------------|
| Nom | saisi par le joueur |
| PV max | [selon le personnage] |
| PV de départ | [selon le personnage] |
| Attaque 1 (classique) | [selon le personnage] |
| Attaque 2 (splash damage) | [selon le personnage] |
| Potions de départ | [ex : 0] |

### Les 3 personnages

| Personnage | Profil | PV | Attaque 1 | Attaque 2 |
|------------|--------|----|-----------|-----------|
| Perso 1 | `bts_dev` | 150 | Syntax Error | Boucle Infinie |
| Perso 2 | `bts_reseau` | 150 | Coupure de switch | rm -rf* / |
| Perso 3 | `pas_bts` | 100 | Lancer de clé USB | Cri de panique |

## 👹 Ennemis

| Ennemi | PV | Attaque | Lieu | Particularité |
|--------|----|---------|------|---------------|
| Boss 1 (SQL et NoSQL) | [ ] | [ ] | Étage 0 | Dev : dégâts infligés ×2 / Infra : dégâts reçus ×1.5 |
| Boss 2 (VMware et Docker) | [ ] | [ ] | Étage 1 | Infra : dégâts infligés ×2 / Dev : dégâts reçus ×1.5 |
| Boss final (Hysterium) | [ ] | [ ] | Étage 2 | Inaccessible tant que les Boss 1 et 2 ne sont pas vaincus |

Chaque ennemi ne possède **qu'une seule attaque**.

## ⚙️ Règles du jeu

**Combat (tour par tour)**
- À chaque tour, le joueur peut utiliser un item et choisir entre ses deux attaques :
  - **Attaque 1** : le joueur choisit l'ennemi visé
  - **Attaque 2** : touche tous les ennemis (splash damage)
- Les ennemis n'ont qu'une seule attaque ; celui qui attaque est choisi au hasard parmi les ennemis vivants
- Formule des dégâts : [ex : dégâts = attaque × multiplicateurs (boss, équipement, boost)]
- Les PV ne descendent jamais sous 0
- Fin du combat : dès que le héros ou tous les ennemis sont à 0 PV

**Bonus / malus selon le profil**
- Boss 1 (étage 0) : dev → dégâts ×2 ; infra → dégâts reçus ×1.5
- Boss 2 (étage 1) : infra → dégâts ×2 ; dev → dégâts reçus ×1.5

**Inventaire / items**

| Item | Effet | Limite |
|------|-------|--------|
| Clé USB | Restaure [x] PV | Jusqu'à 3 |
| Disque Dur | Restaure [x] PV | 1 seul |
| USB Killer | Attaque ×2 [sur 1 tour / 1 combat ?] | [ ] |

- Utiliser un item retire 1 unité du stock
- Les PV ne dépassent jamais le maximum
- Utilisation impossible si le stock est à 0 ; stock jamais négatif

**Équipement** (non cumulable : un seul équipé à la fois)

| Équipement | Effet |
|------------|-------|
| ChatGPT | ×1.25 sur les dégâts et les PV |
| Gemini | ×1.70 sur les dégâts et les PV |
| Claude | ×2 sur les dégâts et les PV |

**Gestion des erreurs**
- Choix invalide dans un menu → message d'erreur, le jeu continue

## 📁 Structure du projet

```
[nom-du-projet]/
├── src/
│   ├── Main.java          # point d'entrée, boucle de menu
│   ├── [Combat.java]      # règles de combat
│   ├── [Inventaire.java]  # items et stock
│   └── [Aventure.java]    # étages, boutiques et dialogues
├── test/
│   └── [CombatTest.java, InventaireTest.java…]
├── .gitignore
└── README.md
```

---

Projet réalisé en duo : conception, code Java, tests JUnit, débogage et documentation par **Marylou Dumas** et **Mylo Wierez**.
