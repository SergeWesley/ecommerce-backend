# Referencement Services
Ce projet implémente un microservice de référencement (gestion des produits, stocks, commandes et catégories) en Java avec Spring Boot.

Le code suit une architecture hexagonale (ports & adapters) :

- Domaine (core) : règles métier, modèles et services de domaine
- Application : ports (interfaces) et services applicatifs qui orchestrent le domaine
- Adapters : contrôleurs REST, repositories JPA, consommateurs Kafka, mappers et entités de persistance

Table des matières
- Présentation
- Architecture et packages
- Tests
- Fichiers importants

Présentation
-----------
Ce service expose des API REST pour gérer des produits, des stocks, des commandes et des catégories. Il utilise JPA pour la persistance (PostgreSQL en prod, H2 en test), MapStruct pour le mapping DTO/domain, Kafka pour la consommation d'événements de promotion, et Flyway est disponible mais désactivé par défaut.

Architecture et packages
------------------------
Le code est organisé selon l'architecture hexagonale. Les packages principaux sont :

- `fr.univlille.sra1.groupeD.referencement_services.domain` : modèles métier (Product, Stock, Order, Category) et services de domaine (`*DomainService`).
- `fr.univlille.sra1.groupeD.referencement_services.application` : configuration applicative, ports (interfaces de repository), services applicatifs (`ProductService`, `OrderService`, `StockService`) et mappers (MapStruct).
- `fr.univlille.sra1.groupeD.referencement_services.adapter` : adaptateurs externes
	- `controller` : classes REST (ex : `ProductController`, `OrderController`, `StockController`) et DTOs de requête/réponse.
	- `repository` : implémentations des ports pour JPA (`*RepositoryImpl`), entités JPA et interfaces `jpaRepository`.
	- `messaging` : consommateurs Kafka et DTOs d'événements (`PromotionCreatedEvent`, `PromotionDeletedEvent`).

Cette organisation permet d'isoler le coeur métier des détails d'infrastructure.

Tests
-----
Des tests unitaires sont présents sous `src/test/java`.

Fichiers et classes importantes
-------------------------------
- `ReferencementServicesApplication` : point d'entrée Spring Boot.
- `domain/model` : classes `Product`, `Stock`, `Order`, `Category`, `OrderLine`, `Type`.
- `domain/service` : règles métiers (`ProductDomainService`, `StockDomainService`, `OrderDomainService`).
- `application/port` : interfaces de repository (`ProductRepository`, `StockRepository`, `OrderRepository`, `OrderLineRepository`, `CategoryRepository`).
- `adapter/repository` : implémentations JPA et entités (`*Entity`, `*JPARepository`).
- `adapter/controller` : endpoints REST et DTOs de request/response.
- `adapter/messaging` : consommateurs Kafka pour les événements de promotion.

Endpoints REST
--------------
Les endpoints exposés par le service (base path : `/api`) :

1) Product
-----------
- GET `/api/product/{id}`
	- Description : Récupère un produit par son identifiant.
	- Réponse : `ProductResponse` (détails du produit).

- GET `/api/product/search`
	- Description : Recherche paginée de produits par catégories, marques, nom, référence ou promotion.
	- Paramètres query :
		- `categories` (List<String>, optional)
		- `brands` (List<String>, optional)
		- `name` (String, optional)
		- `reference` (String, optional)
		- `promotionId` (Long, optional)
		- `page` (int, optional, default=10)
	- Réponse : `Page<ProductSearchResponse>` (page de résultats contenant ref, nom, prix, ...).

- GET `/api/product/searchRefOnly`
	- Description : Recherche paginée par références seulement.
	- Paramètres query : `references` (List<String>), `page` (int, default=10)
	- Réponse : `Page<ProductSearchResponse>`.

- PUT `/api/product/modify/{id}`
	- Description : Modifie un produit existant.
	- Body : `ProductRequest` (voir plus bas pour la structure)
	- Réponse : `ResponseEntity<Boolean>` (true si succès, false si entité non trouvée).

- POST `/api/product/add`
	- Description : Ajoute un nouveau produit.
	- Body : `ProductRequest` { reference, name, price, categories: [{name}], type }
	- Réponse : `ProductEntity` (entité persistée).

- DELETE `/api/product/delete/{id}`
	- Description : Supprime un produit par id.

- GET `/api/product/exists/reference/{reference}`
	- Description : Vérifie l'existence d'un produit par référence.
	- Réponse : `ResponseEntity<Boolean>`.

- GET `/api/product/exists/{productId}`
	- Description : Vérifie l'existence d'un produit par id.
	- Réponse : `ResponseEntity<Boolean>`.

2) Order
---------
- GET `/api/order/{id}`
	- Description : Récupère une commande par id.
	- Réponse : `OrderResponse`.

- POST `/api/order/add`
	- Description : Crée une nouvelle commande (enregistrement de la demande).
	- Body : `OrderRequest` { orderLines: [{ productName, productRef, qty }] }
	- Réponse : boolean (succès ou échec d'ajout).

- PATCH `/api/order/{orderID}/valid`
	- Description : Valide une commande (opération métier : réserver / confirmer les stocks).
	- Réponse : `ResponseEntity<Boolean>` (résultat de la validation).

- POST `/api/order/refuse`
	- Description : Traite des retours/refus de produits pour une commande.
	- Body : List<RefusedProductRequest> où chaque élément a : { numero, productRef, qty }
	- Réponse : `ResponseEntity<List<RefusedProductResponse>>` (produits refusés traités).

3) Stock
--------
- GET `/api/stock/{id}`
	- Description : Récupère les informations de stock d'un enregistrement par id.
	- Réponse : `StockResponse`.

- GET `/api/stock/expired`
	- Description : Liste les stocks expirés.
	- Réponse : `List<StockResponse>`.

- POST `/api/stock/update`
	- Description : Met à jour le stock (quantité, date d'expiration, lot...).
	- Body : `StockRequest` { productReference, qty, expirationDate, lot, updateExpirationDate }
	- Réponse : `StockResponse` (stock mis à jour).

- DELETE `/api/stock/delete/id/{id}`
	- Description : Supprime un enregistrement de stock par identifiant.

- DELETE `/api/stock/delete/lot/{lot}`
	- Description : Supprime les stocks correspondant à un lot.

Corps (DTO) importants
----------------------
- `ProductRequest` :
	- `reference` (String)
	- `name` (String)
	- `price` (float)
	- `categories` (Set<CategoryRequest>) where `CategoryRequest { name }`
	- `type` (TypeRequest) — enum: `Classic`, `PERISHABLE`

- `StockRequest` :
	- `productReference` (String)
	- `qty` (int)
	- `expirationDate` (Date)
	- `lot` (String)
	- `updateExpirationDate` (boolean)

- `OrderRequest` :
	- `orderLines` (List<OrderLineRequest>) where `OrderLineRequest { productName, productRef, qty }`

- `RefusedProductRequest` :
	- `numero` (Long)
	- `productRef` (String)
	- `qty` (int)

Exemples rapides
----------------
Créer un produit (exemple JSON pour `ProductRequest`):

```json
{
	"reference": "REF-001",
	"name": "Produit exemple",
	"price": 12.5,
	"categories": [{"name":"Alimentation"}],
	"type": "Classic"
}
```

Mettre à jour le stock (exemple JSON pour `StockRequest`):

```json
{
	"productReference": "REF-001",
	"qty": 100,
	"expirationDate": "2025-12-31T00:00:00.000+0000",
	"lot": "LOT-123",
	"updateExpirationDate": true
}
```

Créer une commande (exemple JSON pour `OrderRequest`):

```json
{
	"orderLines": [
		{ "productName": "Produit exemple", "productRef": "REF-001", "qty": 2 }
	]
}
```

Structures de réponse (exemples JSON)
-----------------------------------

1) `ProductResponse` (exemple)

```json
{
	"reference": "REF-001",
	"name": "Produit exemple",
	"price": 12.5,
	"basePrice": 15.0,
	"previousPrice": 13.0,
	"categories": [ { "name": "Alimentation" } ],
	"stock": [ { "lot":"LOT-123", "productReference":"REF-001", "productName":"Produit exemple", "qty":100, "expirationDate":"2025-12-31T00:00:00.000+0000" } ],
	"type": "Classic"
}
```

2) `ProductSearchResponse` (exemple)

```json
{
	"reference": "REF-001",
	"name": "Produit exemple",
	"price": 12.5,
	"previousPrice": 13.0
}
```

3) `StockResponse` (exemple)

```json
{
	"lot": "LOT-123",
	"productReference": "REF-001",
	"productName": "Produit exemple",
	"qty": 100,
	"expirationDate": "2025-12-31T00:00:00.000+0000"
}
```

4) `OrderResponse` (exemple)

```json
{
	"numero": 123,
	"orderDate": "2025-01-01T12:00:00.000+0000",
	"orderLines": [ { "productRef":"REF-001", "productName":"Produit exemple", "qty":2 } ],
	"validated": false
}
```

5) `RefusedProductResponse` (exemple)

```json
{
	"productRef": "REF-001",
	"qty": 1
}
```

UML d'architecture 
-----------------------------------

![](../docs/uml/referencement/img/architecture.svg)

UML des models
-----------------------------------

![](../docs/uml/referencement/img/models.svg)


