package org.example.domain;

final class CatalogSync {
    private CatalogSync() {
    }

    static boolean isValidBook(Book book) {
        return book != null
                && !book.getTitle().isBlank()
                && !book.getAuthor().isBlank()
                && book.getCopies() >= 0;
    }

    static int countItems(Catalog catalog) {
        return catalog.rawBooks().size();
    }
}