package ar.com.educacionit.editclase1.data;

import java.util.ArrayList;
import java.util.List;

import ar.com.educacionit.editclase1.Book;

// Singleton
public class BooksDataStore {

    private static BooksDataStore store;

    public static BooksDataStore getInstance() {
        if (store == null) {
            store = new BooksDataStore();
        }
        return store;
    }

    private List<Book> books;

    private BooksDataStore() {
        books = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }
}
