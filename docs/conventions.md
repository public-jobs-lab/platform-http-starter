# Conventions

## Messages HTTP

- Les messages retournés au client sont en français.
- Les messages techniques de Spring ne sont jamais exposés.
- Les détails techniques sont réservés aux logs lorsqu'ils sont utiles.

## Tests

- Chaque comportement HTTP est couvert par un test d'intégration.
- Les réponses JSON sont comparées avec les objets du contrat public.

## Architecture

- Une responsabilité par classe.
- Les abstractions ne sont créées qu'en présence d'un besoin réel.
- Les dépendances vers Spring restent dans la couche HTTP.