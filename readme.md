# Ecommerce Backend

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.5-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![Kafka](https://img.shields.io/badge/Kafka-7.9.0-black)

> Projet universitaire - Master 2 SRA1 - Université de Lille

## Table des matières

- [Présentation du projet](#présentation-du-projet)
- [Technologies utilisées](#technologies-utilisées)
- [Architecture](#architecture)
- [Prérequis](#prérequis)
- [Installation et lancement](#installation-et-lancement)
- [Configuration des ports](#configuration-des-ports)
- [API Documentation](#api-documentation)
- [Données de test](#-données-de-test)
- [Tests](#tests)
- [Kafka Topics](#kafka-topics)
- [Outils de monitoring](#outils-de-monitoring)
- [Commandes utiles](#commandes-utiles)
- [Troubleshooting](#troubleshooting)
- [Détails de l'architecture](#détails-de-larchitecture)
- [Communication Microservices](#communication-microservices)

## Présentation du projet

Ce projet implémente une architecture **microservices** pour la gestion d'un système e-commerce avec deux services principaux :

### Promotion Services (Port 8080)

- Gestion des promotions (création, modification, suppression)
- Gestion des paniers clients
- Application automatique des promotions aux paniers
- Calcul des prix avec réductions

### Référencement Services (Port 8081)

- Gestion du catalogue de produits
- Référencement et mise à jour des produits
- Synchronisation avec le service de promotions

Les services communiquent entre eux via **Kafka** (événements asynchrones) et **REST API** (requêtes synchrones).

## Technologies utilisées

| Technologie | Version | Usage                         |
| ----------- | ------- | ----------------------------- |
| Java        | 21      | Langage de programmation      |
| Spring Boot | 3.5.5   | Framework backend             |
| PostgreSQL  | 16      | Base de données               |
| Kafka       | 7.9.0   | Message broker                |
| Maven       | -       | Gestionnaire de dépendances   |
| Docker      | -       | Conteneurisation              |
| Adminer     | 4       | Interface de gestion BDD      |
| AKHQ        | -       | Interface de monitoring Kafka |

## Architecture

Ce projet contient plusieurs services (`promotion_services` et `referencement_services`) qui peuvent être lancés à l'aide de **Docker** et **Maven**.  
Un `Makefile` est fourni pour simplifier les commandes de démarrage.

## Prérequis

- [Docker](https://docs.docker.com/get-docker/) installé et en cours d’exécution
- [Docker Compose](https://docs.docker.com/compose/install/) installé
- [Maven](https://maven.apache.org/install.html) installé
- [Make](https://www.gnu.org/software/make/) disponible (souvent déjà présent sous Linux/macOS)

## Installation et lancement

### 1. Cloner le projet

```bash
git clone <url-du-repo>
cd project-eservices-group-d
```

### 2. Initialiser l'infrastructure (Docker)

Cette commande lance PostgreSQL, Adminer et Kafka :

```bash
make init
```

### 3. Lancer un service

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

## Configuration des ports

| Service                | Port | URL                                       |
| ---------------------- | ---- | ----------------------------------------- |
| Promotion Services     | 8080 | http://localhost:8080                     |
| Référencement Services | 8081 | http://localhost:8081                     |
| PostgreSQL             | 5432 | jdbc:postgresql://localhost:5432/stock_db |
| Adminer (DB UI)        | 8088 | http://localhost:8088                     |
| Kafka Broker           | 9092 | localhost:9092                            |
| AKHQ (Kafka UI)        | 3000 | http://localhost:3000                     |

### Identifiants PostgreSQL

- **Database:** `stock_db`
- **Username:** `stock_user`
- **Password:** `stock_password`

## API Documentation

Les deux services exposent une documentation OpenAPI/Swagger accessible via :

- **Promotion Services:** http://localhost:8080/swagger-ui.html
- **Référencement Services:** http://localhost:8081/swagger-ui.html

Des scénatios de tests sont disponible en fichier json pour :

- [promotion](./promotion_services/api_exemples.json)
- [referencement](./referencement_services/api_examples.json)

### Exemples d'endpoints

#### Promotion Services (8080)

```bash
# Récupérer toutes les promotions
GET http://localhost:8080/promotion/product

# Créer une promotion
POST http://localhost:8080/promotion/product

# Récupérer un panier
GET http://localhost:8080/cart/{cartId}
```

#### Référencement Services (8081)

```bash
# Récupérer tous les produits
GET http://localhost:8081/api/product/search

# Créer un produit
POST http://localhost:8081/api/product/add

# Récupérer un produit
GET http://localhost:8081/api/product/{productId}
```

## 💾 Données de test

Les services sont initialisés avec des données de test via les fichiers `data.sql` :

- `promotion_services/src/main/resources/data.sql`
- `referencement_services/src/main/resources/data.sql`

Ces fichiers sont exécutés automatiquement au démarrage (configuration : `spring.sql.init.mode=always`).

⚠️ **Note:** Les bases de données sont recréées à chaque redémarrage (`spring.jpa.hibernate.ddl-auto=create-drop`).

## Tests

### Lancer tous les tests

```bash
# Depuis la racine du projet
mvn test

# Pour un service spécifique
cd promotion_services && mvn test
cd referencement_services && mvn test
```

### Rapports de tests

Les rapports de tests sont générés dans :

- `promotion_services/target/surefire-reports/`
- `referencement_services/target/surefire-reports/`

### Coverage

```bash
mvn clean test jacoco:report
```

## Kafka Topics

Les services communiquent via Kafka avec les topics suivants :

| Topic               | Producer               | Consumer               | Description                                                  |
| ------------------- | ---------------------- | ---------------------- | ------------------------------------------------------------ |
| `product-events`    | Référencement Services | Promotion Services     | Événements de produits (création, modification, suppression) |
| `promotion-created` | Promotion Services     | Référencement Services | Événements de promotions                                     |

### Types d'événements

- `PromotionCreatedEvent`
- `PromotionDeletedEvent`

## Outils de monitoring

### AKHQ - Interface Kafka

Accès : http://localhost:3000

Permet de :

- Visualiser les topics et leurs messages
- Voir les groupes de consommateurs
- Surveiller les offsets
- Déboguer les messages Kafka

### Adminer - Interface PostgreSQL

Accès : http://localhost:8088

Permet de :

- Explorer les schémas et tables
- Exécuter des requêtes SQL
- Gérer les données
- Visualiser la structure de la base

**Connexion:**

- Système : PostgreSQL
- Serveur : postgres
- Utilisateur : stock_user
- Mot de passe : stock_password
- Base de données : stock_db

## Commandes utiles

### Docker

```bash
# Voir les logs de tous les conteneurs
docker-compose logs -f

# Voir les logs d'un conteneur spécifique
docker-compose logs -f postgres
docker-compose logs -f kata-kafka

# Arrêter tous les conteneurs
docker-compose down

# Arrêter et supprimer les volumes (⚠️ efface les données)
docker-compose down -v

# Redémarrer un conteneur
docker-compose restart postgres
docker-compose restart kata-kafka

# Voir l'état des conteneurs
docker-compose ps
```

### Maven

```bash
# Nettoyer et compiler
mvn clean install

# Compiler sans lancer les tests
mvn clean install -DskipTests
```

### Kafka

```bash
# Lister les topics
docker exec kata-kafka kafka-topics --bootstrap-server localhost:9092 --list

# Créer un topic manuellement
docker exec kata-kafka kafka-topics --bootstrap-server localhost:9092 --create --topic mon-topic --partitions 3 --replication-factor 1

# Consommer des messages d'un topic
docker exec kata-kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic product-events --from-beginning
```

## Troubleshooting

### Les ports sont déjà utilisés

```bash
# Identifier le processus utilisant un port (ex: 8080)
lsof -i :8080

# Tuer le processus
kill -9 <PID>
```

### Kafka ne démarre pas

1. Vérifier que Zookeeper est bien démarré :
   ```bash
   docker-compose logs kata-zookeeper
   ```
2. Redémarrer Kafka :
   ```bash
   docker-compose restart kata-kafka
   ```

### Erreur de connexion à PostgreSQL

1. Vérifier que le conteneur est bien démarré :
   ```bash
   docker-compose ps postgres
   ```
2. Vérifier les logs :
   ```bash
   docker-compose logs postgres
   ```
3. Attendre que PostgreSQL soit complètement initialisé (le healthcheck doit être "healthy")

### Les services Spring Boot ne démarrent pas

1. Vérifier que l'infrastructure Docker est bien lancée :
   ```bash
   make init
   ```
2. Attendre quelques secondes que PostgreSQL et Kafka soient prêts
3. Vérifier les logs du service pour identifier l'erreur

### Nettoyer complètement le projet

```bash
# Arrêter tous les conteneurs et supprimer les volumes
docker-compose down -v

# Nettoyer Maven
mvn clean

# Relancer l'infrastructure
make init
```

### Les données ne sont pas initialisées

Vérifier que les fichiers `data.sql` sont bien présents et que la configuration contient :

```properties
spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true
```

## Détails de l'architecture

Les services ont été conçu selon le principe de l'**architecture hexagonale**.  
Cette approche permet de séparer clairement le **cœur métier** (domaine et logique applicative) des **interfaces externes** (REST, bases de données, messaging, etc.).

- **Domain/model** : contient les entités métier et les règles de gestion (ex : `Promotion`, `Cart`, calcul des promotions).
- **Domain/port** : définissent des interfaces abstraites pour accéder aux ressources externes (ex : `ProductServicePort`, `CartRepository`).
- **Infra** : implémentent ces ports pour communiquer avec des systèmes externes (REST API, base de données, Kafka).

Cette architecture favorise :

- La **testabilité**, car le cœur métier peut être testé indépendamment des infrastructures.
- La **maintenabilité**, car les changements dans les technologies externes n'impactent pas la logique métier.
- La **flexibilité**, permettant d'ajouter facilement de nouveaux adaptateurs (ex : passer de Kafka à RabbitMQ, ou d'une base PostgreSQL à MongoDB).

### Promotion_service

![models](./docs/uml/promotion_services/img/models.svg)
![class](./docs/uml/promotion_services/img/architecture.svg)

### Referencement_service

![Diagramme UML](./docs/uml/referencement/img/architecture.svg)

#### Base de données

Du fait des attributs communs des différentes promotions et des promotions spéciales, toutes les promotions étendent des parents communs qui étendent elles-mêmes la table **Promotion**  
![models](./docs/uml/promotion_services/img/bdd.png)

## Communication Microservices

### Communication avec les clients HTTP

Les microservices exposent des **API REST** permettant aux clients externes (interfaces web, applications, etc.) de communiquer avec eux via des requêtes HTTP.  
Chaque service est responsable de la gestion de ses propres ressources et fournit les points d'accès nécessaires à leur manipulation (création, lecture, mise à jour, suppression).

### Communication entre microservices

Les microservices doivent également **échanger entre eux** afin de maintenir la cohérence de leurs bases de données respectives.  
Par exemple, le service **PromotionServices** doit pouvoir récupérer les informations des produits gérés par un autre service.

Pour cela, deux modes de communication complémentaires sont utilisés :

- **Kafka** : pour la propagation des événements liés à la modification d'objets (création, mise à jour, suppression). Cela permet une communication asynchrone et réactive entre les services.
- **API REST** : pour la récupération ponctuelle d'informations ou de données détaillées d'un autre service.

![microservices](./docs/uml/promotion_services/img/microservices.png)
