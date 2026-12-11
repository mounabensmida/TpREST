package tn.enicarthage.bookdetails;

import java.util.Arrays;
import java.util.List;

public record Category(String id, String type, String description) {

    private static final List<Category> categories = Arrays.asList(
            new Category("cat-1", "Fantasy", "Livres de fantasy et de magie"),
            new Category("cat-2", "Science-fiction", "Livres de science-fiction"),
            new Category("cat-3", "Programming", "Livres d'informatique et de programmation"),
            new Category("cat-4", "Adventure", "Romans d'aventure"),
            new Category("cat-5", "Horror", "Romans d'horreur")
    );

    public static Category getById(String id) {
        return categories.stream()
                .filter(category -> category.id().equals(id))
                .findFirst()
                .orElse(null);
    }
}
