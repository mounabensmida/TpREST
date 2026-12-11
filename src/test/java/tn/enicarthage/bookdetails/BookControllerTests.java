package tn.enicarthage.bookdetails;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;

@GraphQlTest(BookController.class)
class BookControllerTests {

    @Autowired
    private GraphQlTester graphQlTester;

    @Test
    void bookByIdRetourneLeLivreEtSonAuteur() {
        String document = """
                query bookDetails {
                  bookById(id: "book-1") {
                    id
                    name
                    pageCount
                    author { id firstName }
                    category { id type description }
                  }
                }
                """;

        graphQlTester.document(document)
                .execute()
                .path("bookById.name").entity(String.class).isEqualTo("Harry Potter and the Philosopher's Stone")
                .path("bookById.pageCount").entity(Integer.class).isEqualTo(223)
                .path("bookById.author.firstName").entity(String.class).isEqualTo("Joanne")
                .path("bookById.category.type").entity(String.class).isEqualTo("Fantasy");
    }

    @Test
    void addBookAjouteUnLivre() {
        String mutation = """
                mutation {
                  addBook(id: "book-6", name: "A", pageCount: 300, authorId: "author-6", categoryId: "cat-1") {
                    id
                    name
                    pageCount
                  }
                }
                """;

        graphQlTester.document(mutation)
                .execute()
                .path("addBook.id").entity(String.class).isEqualTo("book-6")
                .path("addBook.pageCount").entity(Integer.class).isEqualTo(300);
    }
}
