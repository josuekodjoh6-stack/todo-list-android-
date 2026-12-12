# Todo List — Android

Application native Android en Java, organisée autour des trois écrans des croquis : liste des tâches, détail d’une tâche et création d’une tâche.

## Ouvrir dans Android Studio

1. Ouvrir Android Studio et choisir **Open**.
2. Sélectionner le dossier racine qui contient `settings.gradle`.
3. Laisser Gradle synchroniser le projet, puis lancer la configuration **app** sur un émulateur ou un téléphone Android.

Le projet utilise le plugin Android Gradle 8.6.1, compile avec le SDK 35 et accepte Android 6.0 (API 23) et versions ultérieures. Android Studio doit disposer d’un JDK 17 et du SDK Android 35.

## Écrans et fonctions

- **Liste** : ajoute une tâche, affiche son titre et sa date, ouvre son détail, coche une tâche terminée et supprime une tâche.
- **Détail** : présente le titre, la date, la description et le statut, avec suppression.
- **Création** : saisit un titre obligatoire, une description, une date de fin avec le sélecteur Android et un statut.
- **Données** : sauvegarde locale en JSON dans `SharedPreferences`. Elles restent disponibles après fermeture de l’application.

## Rôle des fichiers principaux

- `MainActivity.java` construit la liste et gère les actions sur chaque tâche.
- `TaskFormActivity.java` valide et enregistre le formulaire.
- `TaskDetailActivity.java` présente une tâche sélectionnée.
- `Task.java` représente une tâche et sa conversion JSON.
- `TaskStore.java` lit et écrit la liste locale.
- `res/layout/` contient les interfaces XML ; `res/values/` et `res/drawable/` portent les styles et ressources visuelles.

## Flux d’une tâche

Le formulaire crée un identifiant unique et ajoute l’objet à la liste enregistrée. L’écran principal recharge cette liste à chaque retour. La case à cocher met à jour le statut et le style du titre ; la suppression retire la tâche du stockage. L’écran détail relit l’objet sélectionné par son identifiant.

Les croquis fournis servent de référence aux interfaces. Les autres éléments visibles sur le tableau (compte GitHub, vidéo de présentation et modalités de remise) sont des consignes de livrable séparées ; aucun dépôt distant ni vidéo n’est créé par ce projet local.
