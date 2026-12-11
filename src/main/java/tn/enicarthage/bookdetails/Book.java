package tn.enicarthage.bookdetails;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record Book(String id, String title, String authorId, String categoryId, int pageCount) {

    private static final List<Book> books = new ArrayList<>(Arrays.asList(
            new Book("book-1", "Harry Potter and the Philosopher's Stone", "author-1", "cat-1", 223),
            new Book("book-2", "Effective Java", "author-2", "cat-3", 416),
            new Book("book-3", "The Hitchhiker's Guide to the Galaxy", "author-3", "cat-2", 208),
            new Book("book-4", "Moby Dick", "author-4", "cat-4", 635),
            new Book("book-5", "Interview with the Vampire", "author-5", "cat-5", 371)
    ));

    public static Book getById(String id) {
        return books.stream()
                .filter(book -> book.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static void addBook(Book book) {
        books.add(book);
    }
}
