# Spider Game — BE1 (INF_A3)

Projet réalisé en binôme dans le cadre du cours **INF_A3 : Java for Graphical and Mobile Programming** à Centrale Lyon.

* **Auteurs :** Célia Garreau & Skander Kaidali
* **Encadrant :** Stéphane Derrode
* **Date de rendu :** 12 octobre 2026

---

## Présentation du jeu

Spider Game est un jeu de stratégie abstrait à deux joueurs sur une grille $3 \times 3$. Chaque joueur dispose de 3 pions (bleus pour le Joueur 1, rouges pour le Joueur 2).

La partie se déroule en deux étapes :
1. **Phase de placement :** les joueurs posent tour à tour leurs 3 pions sur des cases libres.
2. **Phase de déplacement :** à tour de rôle, chaque joueur sélectionne l'un de ses pions puis le déplace vers une case vide orthogonalement adjacente (déplacement diagonal interdit).

**Condition de victoire :** le premier joueur qui aligne ses 3 pions (ligne, colonne ou diagonale) remporte la partie, que ce soit pendant le placement ou les déplacements.

---

## Architecture du projet

L'application respecte le modèle demandé :

* **Modèle (`com.s7infa3.spider.model`) :** `Board`, `Cell`, `Piece`, `Player` et l'énumération `PlayerColor`. Ce paquetage est complètement indépendant de l'interface graphique (aucun import `java.awt` ou `javax.swing`).
* **Vue (`com.s7infa3.spider.view`) :** `GamePanel`, qui hérite du `GridPanel` vu au TD5. Il se charge du tracé de la grille, de l'affichage des pions et de la surbrillance de sélection.
* **Contrôleur (`com.s7infa3.spider.controller`) :** `SpiderGame`, qui instancie la fenêtre `JFrame`, gère l'état de la partie (alternance des tours, validation des règles, victoire) et relaie les clics de la souris.

---

## Compilation et exécution

Le projet utilise Maven.

Pour compiler le code source :
```bash
mvn compile
```

## Version web

La version web du jeu est prête pour GitHub Pages. Après avoir sélectionné **GitHub Actions** comme source dans **Settings > Pages**, elle sera accessible à l’adresse https://skaidali.github.io/spidergame/

Le site statique se trouve dans `site/`. Une fois Pages activé, chaque mise à jour de la branche `main` déclenche automatiquement sa publication via GitHub Actions.
