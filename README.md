# Système de Microservices - MS-PRODUITS, MS-COMMANDES, MS-PAIEMENTS

Ce projet contient trois microservices Spring Boot pour la gestion des produits, commandes et paiements.

## Architecture

### MS-PRODUITS (Port: 8081)
- **Entité**: Produit (ref, nom, stock)
- **Fonctionnalités**: 
  - CRUD des produits
  - Cache Redis pour les produits
  - Service Registry Eureka

### MS-COMMANDES (Port: 8082)
- **Entité**: Commande (id, date, prix, refProduits, quantite)
- **Fonctionnalités**:
  - CRUD des commandes
  - Communication HTTP avec MS-PRODUITS via Feign Client
  - Publication d'événements Kafka sur le topic "paiement-commande"
  - Cache Redis
  - Service Registry Eureka

### MS-PAIEMENTS (Port: 8083)
- **Entité**: Paiement (id, montant, date, idCommande)
- **Fonctionnalités**:
  - CRUD des paiements
  - Consommation du topic Kafka "paiement-commande"
  - Communication HTTP avec MS-COMMANDES via Feign Client
  - Création automatique de paiements lors de la réception d'événements Kafka
  - Cache Redis
  - Service Registry Eureka

## Technologies Utilisées

- **Spring Boot 4.0.3**
- **Spring Data JPA** - Persistance des données
- **H2 Database** - Base de données en mémoire (peut être remplacée par PostgreSQL)
- **Redis** - Cache
- **Apache Kafka** - Messaging asynchrone
- **Spring Cloud Eureka** - Service Discovery
- **Spring Cloud OpenFeign** - Communication HTTP entre microservices
- **Java 17**

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- Kafka (localhost:9092)
- Redis (localhost:6379)
- Eureka Server (localhost:8761) - optionnel

## Configuration

### Base de données
Chaque microservice utilise H2 en mémoire par défaut. Pour utiliser PostgreSQL, modifiez les fichiers `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nom_db
spring.datasource.username=user
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### Kafka
Assurez-vous que Kafka est démarré sur `localhost:9092`. Le topic `paiement-commande` sera créé automatiquement.

### Redis
Assurez-vous que Redis est démarré sur `localhost:6379`.

## Démarrage

1. Démarrer Kafka et Redis
2. Démarrer Eureka Server (optionnel)
3. Démarrer chaque microservice:
   ```bash
   cd MS-PRODUITS
   mvn spring-boot:run
   
   cd MS-COMMANDES
   mvn spring-boot:run
   
   cd MS-PAIEMENTS
   mvn spring-boot:run
   ```

## API Endpoints

### MS-PRODUITS (http://localhost:8081)
- `GET /api/produits` - Liste tous les produits
- `GET /api/produits/{ref}` - Obtenir un produit par référence
- `POST /api/produits` - Créer un produit
- `PUT /api/produits/{ref}` - Mettre à jour un produit
- `DELETE /api/produits/{ref}` - Supprimer un produit
- `GET /api/produits/{ref}/exists` - Vérifier l'existence d'un produit

### MS-COMMANDES (http://localhost:8082)
- `GET /api/commandes` - Liste toutes les commandes
- `GET /api/commandes/{id}` - Obtenir une commande par ID
- `POST /api/commandes` - Créer une commande (publie un événement Kafka)
- `PUT /api/commandes/{id}` - Mettre à jour une commande
- `DELETE /api/commandes/{id}` - Supprimer une commande
- `GET /api/commandes/produit/{refProduit}` - Obtenir les commandes d'un produit

### MS-PAIEMENTS (http://localhost:8083)
- `GET /api/paiements` - Liste tous les paiements
- `GET /api/paiements/{id}` - Obtenir un paiement par ID
- `POST /api/paiements` - Créer un paiement
- `PUT /api/paiements/{id}` - Mettre à jour un paiement
- `DELETE /api/paiements/{id}` - Supprimer un paiement
- `GET /api/paiements/commande/{idCommande}` - Obtenir les paiements d'une commande

## Flux de Communication

1. **Création de Commande**:
   - Le client appelle MS-COMMANDES pour créer une commande
   - MS-COMMANDES vérifie l'existence du produit via Feign Client vers MS-PRODUITS
   - Si le produit existe, la commande est sauvegardée
   - Un événement est publié sur le topic Kafka "paiement-commande"

2. **Traitement du Paiement**:
   - MS-PAIEMENTS consomme l'événement du topic Kafka
   - Un paiement est automatiquement créé avec le montant de la commande
   - Le paiement est sauvegardé dans la base de données

## Structure des Projets

Chaque microservice suit la structure standard Spring Boot:
```
MS-XXX/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/groupeisi/m2gl/msxxx/
│   │   │       ├── entity/       # Entités JPA
│   │   │       ├── repository/   # Repositories JPA
│   │   │       ├── service/      # Services métier
│   │   │       ├── controller/   # Controllers REST
│   │   │       ├── client/       # Feign Clients (si applicable)
│   │   │       ├── config/       # Configurations (Kafka, etc.)
│   │   │       └── consumer/     # Kafka Consumers (si applicable)
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Notes

- Les bases de données H2 sont en mémoire et seront réinitialisées à chaque redémarrage
- Les configurations peuvent être externalisées via des variables d'environnement
- Le cache Redis améliore les performances pour les lectures fréquentes
- Eureka permet la découverte automatique des services (optionnel si vous utilisez des URLs directes)

## Guide de Test

Consultez le fichier **GUIDE_TEST.md** pour un guide détaillé sur comment tester les microservices.

### Démarrage Rapide

1. Démarrer Kafka et Redis
2. Dans 3 terminaux séparés, lancer :
   ```bash
   # Terminal 1
   cd MS-PRODUITS && mvn spring-boot:run
   
   # Terminal 2
   cd MS-COMMANDES && mvn spring-boot:run
   
   # Terminal 3
   cd MS-PAIEMENTS && mvn spring-boot:run
   ```

3. Tester avec le script PowerShell :
   ```powershell
   .\test-microservices.ps1
   ```

### Test Rapide avec cURL

```bash
# 1. Créer un produit
curl -X POST http://localhost:8081/api/produits \
  -H "Content-Type: application/json" \
  -d '{"ref":"PROD001","nom":"Test","stock":100.0}'

# 2. Créer une commande (déclenche automatiquement un paiement via Kafka)
curl -X POST http://localhost:8082/api/commandes \
  -H "Content-Type: application/json" \
  -d '{"prix":500,"refProduits":"PROD001","quantite":1.0}'

# 3. Vérifier le paiement créé automatiquement
curl http://localhost:8083/api/paiements
```
