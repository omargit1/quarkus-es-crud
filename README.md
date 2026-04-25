# Quarkus + Elasticsearch CRUD

## Prérequis
- Java 17
- Maven
- Elasticsearch lancé sur http://localhost:9200
- Kibana (optionnel)

## Lancer le projet
```bash
mvn quarkus:dev
```

## API

### CREATE / UPDATE
PUT /products/{id}

### READ
GET /products/{id}

### DELETE
DELETE /products/{id}

### SEARCH
GET /products/search?q=keyword

## Exemple JSON
{
  "name": "Laptop",
  "description": "Gaming laptop",
  "price": 1200
}

## Test rapide
curl -X PUT http://localhost:8080/products/1 -H "Content-Type: application/json" -d '{"name":"Laptop","description":"Gaming","price":1200}'
