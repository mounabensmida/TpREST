package tn.enicarthage.bookdetails;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record Author(String id, String firstname, String lastname) {

    private static final List<Author> authors = new ArrayList<>(Arrays.asList(
            new Author("author-1", "Joanne", "Rowling"),
            new Author("author-2", "Joshua", "Bloch"),
            new Author("author-3", "Douglas", "Adams"),
            new Author("author-4", "Herman", "Melville"),
            new Author("author-5", "Anne", "Rice")
    ));

    public static Author getById(String id) {
        return authors.stream()
                .filter(author -> author.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static void addAuthor(Author author) {
        authors.add(author);
    }
}
