# UsmanBot - Application Android de Signaux Binaires

## 🚀 Vue d'ensemble

UsmanBot est une application Android moderne pour suivre et gérer les signaux binaires en temps réel. Elle utilise Jetpack Compose pour l'interface utilisateur et Room pour la persistance des données.

## ✨ Fonctionnalités

- 📊 **Dashboard**: Affichage du statut et des statistiques du bot
- 📈 **Signaux en Temps Réel**: Récupération et affichage des signaux CALL/PUT
- ⚙️ **Paramètres**: Configuration des notifications et préférences
- 🔔 **Notifications Push**: Alertes pour les nouveaux signaux
- 💾 **Historique Local**: Stockage des signaux avec Room Database
- 🌐 **API Integration**: Connexion à votre backend via Retrofit

## 🛠️ Technologies Utilisées

- **Kotlin** - Langage de programmation
- **Jetpack Compose** - UI moderne et réactive
- **Room Database** - Persistance des données locales
- **Retrofit** - Appels API HTTP
- **Coroutines** - Programmation asynchrone
- **WorkManager** - Tâches en arrière-plan
- **Material Design 3** - Design system

## 📋 Requirements

- Android 7.0 (API 24) ou supérieur
- Android Studio Giraffe ou plus récent
- Kotlin 1.8+
- Gradle 8.0+

## 🚀 Démarrage Rapide

### 1. Cloner le repository

```bash
git clone https://github.com/usman99-creator/usmanbot.git
cd usmanbot
```

### 2. Ouvrir dans Android Studio

- Ouvrir Android Studio
- File > Open > Sélectionner le dossier du projet
- Android Studio téléchargera automatiquement les dépendances

### 3. Configurer l'API

Modifier `RetrofitClient.kt` avec l'URL de votre API:

```kotlin
private const val BASE_URL = "https://votre-api.com/"
```

### 4. Compiler et Lancer

```bash
./gradlew build
./gradlew installDebug
```

Ou simplement cliquer sur "Run" dans Android Studio.

## 📁 Structure du Projet

```
usmanbot/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── kotlin/com/usmanbot/signals/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── data/
│   │   │   │   │   ├── database/
│   │   │   │   │   ├── network/
│   │   │   │   ├── service/
│   │   │   │   ├── repository/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screens/
│   │   │   │   │   ├── theme/
│   │   │   ├── res/
│   │   │   └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
└── README.md
```

## 🔧 Configuration

### API Endpoints

Assurez-vous que votre API expose les endpoints suivants:

```
GET  /api/signals       - Liste des signaux
GET  /api/signals/latest - Dernier signal
GET  /api/status       - Statut du bot
```

### Notifications

Les notifications sont configurées avec le canal ID `signal_channel`. Assurez-vous de créer ce canal au démarrage de l'app.

## 📝 Exemple de Signal

```json
{
  "id": 1,
  "pair": "EUR/USD",
  "signal": "CALL",
  "price": 1.0850,
  "timestamp": 1717338000000,
  "accuracy": 0.78,
  "status": "WIN"
}
```

## 🐛 Dépannage

### L'app ne se compile pas
- Vérifier que vous avez installé Android SDK 34
- Lancer `./gradlew clean build`
- Invalider les caches dans Android Studio

### Les signaux ne s'affichent pas
- Vérifier que l'URL de l'API est correcte
- Tester l'API avec Postman
- Vérifier les logs: `adb logcat | grep UsmanBot`

### Les notifications ne fonctionnent pas
- Vérifier les permissions dans les paramètres Android
- S'assurer que POST_NOTIFICATIONS est autorisé

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier LICENSE pour plus de détails.

## 👨‍💻 Auteur

**Usman99** - [GitHub](https://github.com/usman99-creator)

## 🤝 Contribuer

Les contributions sont bienvenues ! Veuillez forker le projet et créer une pull request.

## 📞 Support

Pour toute question ou problème, veuillez créer une issue sur GitHub.

---

**Fait avec ❤️ par UsmanBot Team**
