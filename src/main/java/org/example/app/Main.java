package org.example.app;

import org.example.domain.Book;
import org.example.domain.Catalog;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog("Технічна література");

        Book b1 = new Book("Clean Code", "Роберт Мартін", 3); // повний конструктор
        Book b2 = new Book("Metro 2033", "Дмитро Глуховський"); // скорочений конструктор (1 примірник)

        catalog.addBook(b1);
        catalog.addBook(b2);
        catalog.printCatalog();

        // 1. Спроба додати некоректну книгу (порожня назва)
        Book invalid = new Book("   ", "Автор", 2);
        System.out.println("Додавання некоректної книги: " + (catalog.addBook(invalid) ? "додано" : "відхилено"));

        // 2. Спроба задати від'ємну кількість примірників
        System.out.println("Зміна примірників на -5: " + (b1.setCopies(-5) ? "ок" : "відхилено")
                + " (залишилось: " + b1.getCopies() + ")");

        // 3. Спроба змінити список книг ззовні через getBooks()
        List<Book> externalView = catalog.getBooks();
        try {
            externalView.add(new Book("Test", "Test"));
        } catch (UnsupportedOperationException e) {
            System.out.println("Зміна списку ззовні заблокована (незмінна копія), позицій: " + catalog.getItemCount());
        }

        // 4. Спроба викликати службовий клас CatalogSync з пакета app:
        // CatalogSync.countItems(catalog); // помилка компіляції: недоступний поза пакетом domain

        // 5. Спроба перезаписати final-поля b1.id або b1.title ззовні:
        // b1.id = 99; // помилка компіляції: cannot assign a value to final variable id
    }
}