# Architecture

## Objectif

Le Platform HTTP Starter fournit les composants HTTP communs des microservices Public Jobs Lab.

Il garantit un contrat HTTP homogène entre les différents services tout en restant indépendant de toute logique métier.

## Principes

- Les réponses HTTP sont centralisées.
- Les erreurs HTTP utilisent un format JSON unique.
- Les abstractions sont introduites uniquement lorsqu'un besoin réel apparaît (YAGNI).