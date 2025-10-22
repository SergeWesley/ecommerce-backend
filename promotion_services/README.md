# Promotions Services
Ce projet implémente un microservice de promotion en Java avec Spring Boot.

Le code suit une architecture hexagonale (ports & adapters) :

- Domaine (core) : règles métier, modèles et services de domaine
- Application : ports (interfaces) et services applicatifs qui orchestrent le domaine
- Messaging : contrôleurs REST, repositories JPA, consommateurs Kafka, mappers et entités de persistance

Table des matières
- Présentation
- Architecture et packages
- Tests
- Fichiers importants

Présentation
-----------
Ce service expose des API REST pour gérer des promotions et des panniers avec ou sans promotion.

Architecture et packages
------------------------
Le code est organisé selon l'architecture hexagonale. Les packages principaux sont :

- `fr.univlille.sra1.groupeD.promotion_services.domain` : modèles métier (Product, Stock, Order, Category) et services de domaine.
- `fr.univlille.sra1.groupeD.promotion_services.application` : configuration applicative, ports (interfaces de repository), services applicatifs et mappers (MapStruct).
- `fr.univlille.sra1.groupeD.promotion_services.messagong` : adaptateurs externes

Cette organisation permet d'isoler le coeur métier des détails d'infrastructure.

Tests
-----
Des tests unitaires sont présents sous `src/test/java`.

Endpoints REST
--------------
Exemples 'endpoints exposés par le service :


- GET `/promotion/bulk/{id}`
	- Description : Récupère une promotion groupée par son identifiant.
	- Réponse : `BulkPromotion` (détails de la promotion groupée).

- GET `cart/{idCart}/price`
	- Description : Renvoie le prix total d'un panier avec promotions appliquées.
	- Réponse : `Float` (prix du pannier avec toutes les promotions).

- POST `/simplePromotion/onCart`
	- Description : Applique une promotion sur le cart si celle ci n'est pas déjà utilisé par le user sur l'un de ses carts.
	- Paramètres query : `simplePromotionDto` (SimplePromotionDto)
	- Réponse : `SimplePromotion`.

- GET `/promotion/product`
	- Description : Récupère toutes les promotions produits actives.
	- Réponse : `List<ProductPromotion>` (Vide si aucune promotion active).




UML d'architecture 
-----------------------------------

![](../docs/uml/promotion_services/img/architecture.svg)

UML des models
-----------------------------------

![](../docs/uml/promotion_services/img/models.svg)


