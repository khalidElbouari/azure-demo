package org.cloud.spring.service;

import org.cloud.spring.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class LibraryService {

    private final List<Book> books = new ArrayList<>();

    public LibraryService() {
        books.add(new Book("Le Petit Prince", "Antoine de Saint-Exupéry"));
        books.add(new Book("1984", "George Orwell"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        if (book.getTitle() != null && !book.getTitle().isEmpty()) {
            books.add(book);
        }
    }

    public void deleteBook(String title) {
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book b = iterator.next();
            if (b.getTitle().equalsIgnoreCase(title)) {
                iterator.remove();
                break;
            }
        }
    }
}
