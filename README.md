# SEG 2505 — Laboratoire 10

Application Android Java minimale : une activité avec un compteur de clics.

## Compilation et tests

Prérequis : Java 21, SDK Android 34 et Build-Tools 34.0.0.
Configurer ANDROID_HOME ou un fichier local.properties local (ignoré par Git).

```sh
./gradlew --no-daemon testDebugUnitTest assembleDebug
```

Les quatre tests JUnit vérifient le texte du compteur à zéro, à un et à deux clics,
ainsi que le rejet d’une valeur négative.
L’APK se trouve dans `app/build/outputs/apk/debug/app-debug.apk`.

## CircleCI

La configuration `.circleci/config.yml` définit le workflow `android-ci`.
Le projet CircleCI `SEG2505-Ines-lab10` est connecté au dépôt GitHub.
Le pipeline configuré `build-and-test` utilise `.circleci/config.yml` sur `main`
et un déclencheur sur tous les pushs. Le job exécute les tests puis construit l’APK. Il conserve les résultats JUnit, le rapport HTML
et l’APK debug comme artefacts téléchargeables. Cela constitue une mise à
disposition de l’APK, pas un déploiement en production.

Versions : Android Gradle Plugin 8.4.2, Gradle Wrapper 8.6, JUnit 4.13.2.

Références :
- https://developer.android.com/build/releases/agp-8-4-0-release-notes
- https://docs.gradle.org/current/userguide/compatibility.html
- https://circleci.com/developer/images/image/cimg/android
- https://circleci.com/docs/guides/optimize/artifacts/

Projet CircleCI : https://app.circleci.com/pipelines/circleci/L3Za3p1ZHgdgGZTVDJ7bYY/YMx9cZr5q73iBYNogQihW5
