# Rapport de projet : Gestion d'état et Cycle de vie avec Jetpack Compose

## 1. Présentation du projet
Ce projet consiste en une application de suivi de score et de conversion, développée pour illustrer les mécanismes de persistance des données sous Android. 
L'objectif principal est de démontrer la distinction entre le stockage local éphémère et le stockage persistant au sein d'une architecture structurée.

## 2. Concepts théoriques appliqués
L'implémentation repose sur les piliers du développement Android moderne 
### A. Gestion du State local
L'utilisation de la fonction remember permet de conserver un état au sein d'un composable lors des recompositions. 
Dans ce projet, elle est utilisée pour des éléments dont la perte n'est pas critique lors d'un changement de configuration, comme le contenu temporaire d'un champ de saisie (nom du joueur).

### B. Architecture ViewModel
Pour pallier les limites du remember, notamment la perte de données lors de la rotation de l'appareil ou des changements de configuration, un ViewModel a été intégré.
- Indépendance : Le ViewModel survit à la destruction et à la recréation de l'activité.
- Séparation des préoccupations : La logique métier (incrémentation du score) est isolée de l'interface utilisateur.

### C. Cycle de vie et Effets de bord
Le projet utilise LaunchedEffect pour exécuter des blocs de code lors de l'entrée d'un composable dans la composition.
- Tâches asynchrones : Utilisation du viewModelScope pour simuler un chargement de données sans bloquer le thread principal.
- Simulation réaliste : L'interface réagit à l'état du ViewModel pour afficher un indicateur de progression (CircularProgressIndicator) tant que les données ne sont pas chargées.

## 3. Structure Technique

### Composants principaux
- ScoreViewModel : Hérite de la classe ViewModel. Il expose des états via mutableStateOf et contient la logique de modification sécurisée des données par encapsulation.
- ScoreScreen : Composable principal gérant l'affichage. Il injecte le ViewModel via le délégué viewModel() pour assurer la survie des données.

### Dépendances requises
Le fichier build.gradle doit inclure les bibliothèques suivantes pour le bon fonctionnement du projet :
- androidx.lifecycle:lifecycle-viewmodel-compose : Pour l'intégration des ViewModels dans Compose.
- androidx.compose.material:material-icons-extended : Pour l'accès aux icônes de stockage et de statut.
- androidx.activity:activity-ktx : Pour l'utilisation du délégué by viewModels() au niveau de l'activité.

## 4. Guide de validation
Pour vérifier la bonne gestion du cycle de vie, les tests suivants peuvent être effectués :
1. Initialisation : Au lancement, vérifier que le LaunchedEffect déclenche bien le chargement asynchrone (simulation de 5 secondes).
2. Persistance : Augmenter le score, puis effectuer une rotation de l'écran. Le score doit rester inchangé grâce au ViewModel.
3. Réactivité : Vérifier que l'interface se met à jour automatiquement dès que le status dans le ViewModel passe de "Initialisation..." à "Données prêtes".

---
