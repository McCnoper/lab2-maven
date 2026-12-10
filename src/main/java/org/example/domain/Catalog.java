package org.example.domain;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private final String name;
    private final List<Book> books = new ArrayList<>();

    public Catalog(String name) {
        this.name = (name == null || name.isBlank()) ? "Без назви" : name.trim();
    }

    public String getName() {
        return name;
    }

    public boolean addBook(Book book) {
        if (!CatalogSync.isValidBook(book)) {
            return false;
        }
        return books.add(book);
    }

    public int getItemCount() {
        return CatalogSync.countItems(this);
    }

    public List<Book> getBooks() {
        return List.copyOf(books);
    }

    List<Book> rawBooks() {
        return books;
    }

    public void printCatalog() {
        System.out.println("Каталог: " + name + " | Позицій: " + getItemCount());
        for (Book b : books) {
            System.out.println("  + " + b);
        }
    }
}