package org.example.domain;

public class Book {
    private static int nextId = 1;

    private final int id;
    private final String title;
    private final String author;
    private int copies;

    public Book(String title, String author, int copies) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
        this.copies = Math.max(1, copies);
    }

    public Book(String title, String author) {
        this(title, author, 1);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getCopies() {
        return copies;
    }

    public boolean setCopies(int copies) {
        if (copies < 0) {
            return false;
        }
        this.copies = copies;
        return true;
    }

    @Override
    public String toString() {
        return "#" + id + " \"" + title + "\" (" + author + ") — примірників: " + copies;
    }
}