# Parcs du Gabon

Application Android native (Java, Views/XML) pour découvrir les neuf parcs nationaux du Gabon. L’écran combine une grille de découverte, une liste détaillée et un Spinner qui filtre les deux vues par province. Touchez une entrée pour afficher son résumé.

## Ouvrir et lancer
Ouvrir ce dossier dans Android Studio, synchroniser Gradle puis lancer la configuration `app` sur un émulateur ou appareil Android (API 27+).

## Widgets mis en pratique
- `GridView` : cartes de parcs
- `ListView` : liste descriptive
- `Spinner` : filtre par province

Les données sont embarquées localement; l’application ne demande aucune permission réseau.
