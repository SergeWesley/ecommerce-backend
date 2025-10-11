

# Guide de lancement du projet
Ce projet contient plusieurs services (`promotion_services` et `referencement_services`) qui peuvent être lancés à l’aide de **Docker** et **Maven**.  
Un `Makefile` est fourni pour simplifier les commandes de démarrage.

## Prérequis
- [Docker](https://docs.docker.com/get-docker/) installé et en cours d’exécution
- [Docker Compose](https://docs.docker.com/compose/install/) installé
- [Maven](https://maven.apache.org/install.html) installé
- [Make](https://www.gnu.org/software/make/) disponible (souvent déjà présent sous Linux/macOS)

## Utilisation
### Lancer un service
La commande `start` :
- Lance d’abord les conteneurs définis dans `docker-compose.yml` (`make init`)
- Puis démarre le service demandé via Maven.

```bash
make init
```

#### Lancer **promotion_services** :
```bash
make start SERVICE=promotions
``` 

#### Lancer **referencement_services** :
Se placer dans un nouveau terminal ( logiquement le terminal du premier service lancé est occupé) et lancez la commande : 

```bash
make start SERVICE=referencement
```
