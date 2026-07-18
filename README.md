# Platform HTTP Starter

<p align="center">
    <strong>Bibliothèque HTTP commune de Public Jobs Lab</strong>
</p>

---

## Présentation

Le **Platform HTTP Starter** fournit les composants HTTP communs utilisés par les microservices de la plateforme.

Il centralise notamment :

* les formats de réponses HTTP ;
* la gestion des erreurs ;
* les configurations Spring Boot partagées ;
* les composants techniques réutilisables.

Les composants sont enregistrés automatiquement grâce au mécanisme d'auto-configuration de Spring Boot.

Cette bibliothèque ne contient aucune logique métier.

Elle est conçue pour être intégrée comme dépendance dans les différents microservices de **Public Jobs Lab**.

---

## Stack technique

<p align="center">
    <img src="https://img.shields.io/badge/Java-25-LTS?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
    <img src="https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot">
    <img src="https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
    <img src="https://img.shields.io/badge/Docker-Development-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker">
</p>

---

## Prérequis

<p align="center">
    <img src="https://img.shields.io/badge/Git-Required-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git">
    <img src="https://img.shields.io/badge/Docker_Desktop-Required-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker Desktop">
</p>

Le projet est totalement conteneurisé.

Aucune installation locale de **Java** ou de **Maven** n'est nécessaire.

---

## Démarrage

Clonez le dépôt :

```bash
git clone https://github.com/public-jobs-lab/platform-http-starter.git
cd platform-http-starter
```

### Docker

Le projet peut être démarré avec Docker, indépendamment de l’éditeur utilisé :

```bash
docker compose -f .devcontainer/compose.yaml up --build
```

Pour arrêter l’environnement :

```bash
docker compose -f .devcontainer/compose.yaml down
```

Les dépendances Maven sont conservées dans un volume Docker afin d'améliorer les performances entre les redémarrages.

### Visual Studio Code

Le projet est compatible avec les Dev Containers.

1. Installez l’extension **Dev Containers**.
2. Ouvrez le dépôt avec Visual Studio Code.
3. Exécutez la commande :

```text
Dev Containers: Rebuild and Reopen in Container
```

Le Dev Container s’appuie sur la même configuration Docker Compose que le démarrage Docker classique.

### Autres IDE

Le projet reste indépendant de l’éditeur utilisé.

Vous pouvez utiliser IntelliJ IDEA, Eclipse ou tout autre IDE, à condition de disposer de Docker.

L’environnement peut être lancé avec :

```bash
docker compose -f .devcontainer/compose.yaml up --build
```

---

## Vérification

Une fois l'environnement démarré :

```bash
java --version
```

```bash
mvn --version
```

```bash
mvn test
```

Si les tests passent, l'environnement est correctement configuré.

---

## Documentation

Toute la documentation du projet est disponible dans le dossier :

```text
docs/
```

Elle décrit les choix d'architecture et les conventions du projet.

La documentation évolue en même temps que le code.

---

## Philosophie

Le projet suit les principes suivants :

* Docker First
* Bibliothèque autonome
* Spring Boot Starter
* You Aren't Gonna Need It (YAGNI)
* Conventional Commits
* Tests systématiques
* Documentation synchronisée avec le code

---

## Licence

Distribué sous licence MIT.
