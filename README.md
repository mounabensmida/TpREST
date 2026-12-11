# BookDetails - TP GraphQL (3ING Genie Informatique, ENICarthage)

API GraphQL (Spring Boot + Spring for GraphQL) pour gerer des livres, des auteurs et des categories.

## Prerequis
- Java 17+
- Maven 3.9+ (ou ouvrir le projet dans Eclipse / Spring Tools : *Import > Existing Maven Projects*)

## Lancer
```
mvn spring-boot:run
```
Puis ouvrir GraphiQL : http://localhost:8080/graphiql
Endpoint GraphQL : `POST http://localhost:8080/graphql`

## Tests
```
mvn test
```

## Structure
```
BookDetails/
├── pom.xml
├── requetes-graphiql.graphql        requetes et mutations a copier dans GraphiQL
└── src/
    ├── main/
    │   ├── java/tn/enicarthage/bookdetails/
    │   │   ├── BookDetailsApplication.java
    │   │   ├── Book.java            record (id, title, authorId, categoryId, pageCount)
    │   │   ├── Author.java          record (id, firstname, lastname)
    │   │   ├── Category.java        record (id, type, description)
    │   │   └── BookController.java  @QueryMapping, @SchemaMapping, @MutationMapping
    │   └── resources/
    │       ├── application.properties
    │       └── graphql/schema.graphqls
    └── test/java/tn/enicarthage/bookdetails/BookControllerTests.java
```

## Donnees de test
Livres : `book-1` a `book-5` ; auteurs : `author-1` a `author-5` ; categories : `cat-1` a `cat-5`.
Les donnees sont gardees en memoire : les ajouts disparaissent a l'arret de l'application.
