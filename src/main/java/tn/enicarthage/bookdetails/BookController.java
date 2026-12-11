package tn.enicarthage.bookdetails;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class BookController {

    // ---------- Queries ----------

    @QueryMapping
    public Book bookById(@Argument String id) {
        return Book.getById(id);
    }

    @QueryMapping
    public Author authorById(@Argument String id) {
        return Author.getById(id);
    }

    @QueryMapping
    public Category categoryById(@Argument String id) {
        return Category.getById(id);
    }

    // ---------- Resolveurs des champs imbriques ----------

    @SchemaMapping
    public Author author(Book book) {
        return Author.getById(book.authorId());
    }

    @SchemaMapping
    public Category category(Book book) {
        return Category.getById(book.categoryId());
    }

    // Le schema expose "name" alors que le record Book contient "title"
    @SchemaMapping(typeName = "Book", field = "name")
    public String bookName(Book book) {
        return book.title();
    }

    // Le schema expose "firstName"/"lastName" alors que le record contient "firstname"/"lastname"
    @SchemaMapping(typeName = "Author", field = "firstName")
    public String authorFirstName(Author author) {
        return author.firstname();
    }

    @SchemaMapping(typeName = "Author", field = "lastName")
    public String authorLastName(Author author) {
        return author.lastname();
    }

    // ---------- Mutations ----------

    @MutationMapping
    public Book addBook(@Argument String id, @Argument String name, @Argument int pageCount,
                        @Argument String authorId, @Argument String categoryId) {
        Book newBook = new Book(id, name, authorId, categoryId, pageCount);
        Book.addBook(newBook);
        return newBook;
    }

    @MutationMapping
    public Author addAuthor(@Argument String id, @Argument String firstName, @Argument String lastName) {
        Author newAuthor = new Author(id, firstName, lastName);
        Author.addAuthor(newAuthor);
        return newAuthor;
    }
}
