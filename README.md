# SOS Intervention - Application Android Native

Application Android native d'annuaire pour les experts et intervenants spécialisés dans les urgences domestiques (plomberie, serrurerie, électricité, climatisation, télécom, vitrerie, réparation de machines à café).

## 👥 Membres du Groupe

- **Wafa Sghairi** (Carte Google Maps `MapActivity`, Splash Screen `SplashActivity`, initialisation du projet)
- **Emna Ben Ali** (Modèle `Expert`, Barre de recherche dynamique, Chips de catégories rapides, layouts XML)
- **Fatma Ben Salem** (`ExpertAdapter`, affichage conditionnel, calcul de distance GPS réelle, `DetailActivity` & Intents)

## 🚀 Fonctionnalités

1. **Splash Screen animé (`SplashActivity`)** : Logo SOS vectoriel animé (apparition avec scale + fade + pulsation), dégradé bleu nuit vers rouge corail, slogan « Une urgence ? On arrive. » en jaune sécurité, redirection automatique vers `MainActivity` après 2,5 s.
2. **Recherche + Filtre de disponibilité combinés** : Barre de recherche insensible à la casse et aux accents (`TextWatcher`), `Switch` « Afficher uniquement les disponibles », compteur dynamique d'experts et `EmptyView` « Aucun résultat trouvé ».
3. **Chips de catégories rapides** : Filtrage en un clic par spécialité (`Tous`, `Plomberie`, `Serrurerie`, `Électricité`, `Climatisation`, `Telecom`, `Vitrerie`, `Machine à café`) combiné à la recherche texte et au switch sans réinstanciation de `ExpertAdapter`.
4. **Distance réelle & Tri GPS** : Demande de permissions GPS (`ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION`), calcul de la distance en km par la formule Haversine via `FusedLocationProviderClient` (avec fallback position Sousse `35.8256, 10.6084`), affichage en `km` et tri « Distance (plus proche d'abord) ».
5. **Fiche d'intervention (`DetailActivity`)** : Affichage complet des informations avec rang dans la liste (ex: « Intervenant n°4 sur 12 »). Trois boutons d'intents implicites :
   - **Appeler** : Composeur téléphonique pré-rempli (`ACTION_DIAL`).
   - **Localiser** : Cartographie GPS de l'expert (`ACTION_VIEW`).
   - **Demander un devis** : Application de messagerie pré-remplie (`ACTION_SENDTO`).
6. **Carte Google Maps intégrée (`MapActivity`)** : Marqueurs verts (disponible) et rouges (indisponible), marqueur bleu pour l'utilisateur, cadrage automatique (`LatLngBounds`), et clic sur la fenêtre d'information ouvrant `DetailActivity`.

## 🛠️ Configuration de la clé Google Maps (`MAPS_API_KEY`)

1. Ouvrez la [Google Cloud Console](https://console.cloud.google.com/).
2. Activez le SDK **Maps SDK for Android**.
3. Obtenez votre clé API et ajoutez la variable `MAPS_API_KEY` dans votre fichier `.env` local (qui est ignoré par Git).

## 📝 Structure des Commits du Groupe

- `Wafa Sghairi` : Commits liés à l'architecture initiale, au Splash Screen, et à l'intégration de Google Maps.
- `Emna Ben Ali` : Commits liés au modèle de données, aux layouts XML d'items, à la barre de recherche et aux filtres par spécialités.
- `Fatma Ben Salem` : Commits liés à l'adaptateur personnalisée `ExpertAdapter`, aux calculs de géolocalisation GPS, aux tests et à l'activité de détail.
