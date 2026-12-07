# Fragments — le jeu en application Android

Le jeu lui-même est dans un seul fichier : `app/src/main/assets/index.html`.
Le reste sert à l'emballer dans une application Android.

## Obtenir l'APK

### Option A : avec GitHub, sans rien installer
1. Créez un dépôt sur github.com et envoyez-y le contenu de ce dossier (sur le site : « Add file » puis « Upload files »).
2. Ouvrez l'onglet **Actions**. La construction démarre toute seule et prend environ 3 minutes.
3. Cliquez sur la construction terminée, puis téléchargez **Fragments-apk** en bas de la page. C'est un zip qui contient `app-release.apk`.

### Option B : avec Android Studio
1. Installez Android Studio, puis faites **File › Open** et choisissez ce dossier.
2. Attendez la fin de la synchronisation, qui télécharge ce qu'il faut la première fois.
3. Faites **Build › Build App Bundle(s) / APK(s) › Build APK(s)**, puis cliquez sur « locate » pour trouver le fichier.

## Installer sur le téléphone
Envoyez le fichier `.apk` sur le téléphone (par mail, WhatsApp ou câble) et ouvrez-le.
Android demandera d'autoriser l'installation d'applications « de sources inconnues » : acceptez pour cette fois.

## Ajouter des citations
Dans `index.html`, cherchez `const QUOTES=[`. Chaque ligne est une citation :

```
{id:"n300",a:"hugo",t:"Le texte de la citation.",o:"Œuvre, année",x:"Deux lignes de contexte.",th:"amour",mm:["mot","leurre1","leurre2","leurre3"]},
```

- `id` : un identifiant unique (n300, n301…). Ne changez jamais ceux qui existent déjà.
- `a` : la clé de l'auteur dans `AUTHORS`. Ajoutez-y l'auteur s'il n'existe pas encore.
- `t` : le texte. Pour un retour à la ligne (poésie), écrivez ` / ` avec un espace de chaque côté.
- `th` : le thème (hiver, amour, temps, sagesse, voyage, automne, nature).
- `mm` : pour « Le mot manquant ». La bonne réponse vient en premier, suivie de trois leurres. Le mot doit apparaître tel quel dans le texte.
- `long:1` : à ajouter pour un passage long, réservé à « La grande page » du week-end.
- Pas d'emoji ni de guillemets droits « \" » dans le texte : utilisez les guillemets français « ».

Pour les anagrammes, ajoutez des titres dans `const TITLES=[`.

Après chaque modification, reconstruisez l'APK puis réinstallez-le. La progression de votre mère est conservée.

## Messages surprise
Dans le jeu, faites un **appui long sur le titre « Fragments »** de l'accueil.
Les messages sont enregistrés sur le téléphone où vous les écrivez : il faut donc les saisir sur le sien.
