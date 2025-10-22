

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

## Architecture

Les services  ont été conçu selon le principe de l’**architecture hexagonale**.  
Cette approche permet de séparer clairement le **cœur métier** (domaine et logique applicative) des **interfaces externes** (REST, bases de données, messaging, etc.).

- **Domain/model** : contient les entités métier et les règles de gestion (ex : `Promotion`, `Cart`, calcul des promotions).
- **Domain/port** : définissent des interfaces abstraites pour accéder aux ressources externes (ex : `ProductServicePort`, `CartRepository`).
- **Infra** : implémentent ces ports pour communiquer avec des systèmes externes (REST API, base de données, Kafka).

Cette architecture favorise :
- La **testabilité**, car le cœur métier peut être testé indépendamment des infrastructures.
- La **maintenabilité**, car les changements dans les technologies externes n’impactent pas la logique métier.
- La **flexibilité**, permettant d’ajouter facilement de nouveaux adaptateurs (ex : passer de Kafka à RabbitMQ, ou d’une base PostgreSQL à MongoDB).

### Promotion_service
![models](./docs/uml/promotion_services/img/models.svg)
![class](./docs/uml/promotion_services/img/architecture.svg)

### Referencement_service
![Diagramme UML](./docs/uml/referencement/img/architecture.svg)

#### Base de données
Du fait des attributs communs des différentes promotions et des promotions spéciales, toutes les promotions étendent des parents communs qui étendent elles-mêmes la table **Promotion**  
![models](./docs/uml/promotion_services/img/bdd.png)


## Microservices

### Communication avec les clients HTTP
Les microservices exposent des **API REST** permettant aux clients externes (interfaces web, applications, etc.) de communiquer avec eux via des requêtes HTTP.  
Chaque service est responsable de la gestion de ses propres ressources et fournit les points d’accès nécessaires à leur manipulation (création, lecture, mise à jour, suppression).

### Communication entre microservices
Les microservices doivent également **échanger entre eux** afin de maintenir la cohérence de leurs bases de données respectives.  
Par exemple, le service **PromotionServices** doit pouvoir récupérer les informations des produits gérés par un autre service.

Pour cela, deux modes de communication complémentaires sont utilisés :

- **Kafka** : pour la propagation des événements liés à la modification d’objets (création, mise à jour, suppression). Cela permet une communication asynchrone et réactive entre les services.
- **API REST** : pour la récupération ponctuelle d’informations ou de données détaillées d’un autre service.


![microservices](./docs/uml/promotion_services/img/microservices.png)
