package org.cloud.spring.service;

import org.cloud.spring.model.Book;
import org.cloud.spring.model.AuthorStats;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service de gestion de la bibliothèque
 */
@Service
public class LibraryService {

    private final List<Book> books = new ArrayList<>();

    public LibraryService() {
        // Initialisation avec des données de démo
        books.add(new Book("Le Petit Prince", "Antoine de Saint-Exupéry"));
        books.add(new Book("1984", "George Orwell"));
        books.add(new Book("L'Étranger", "Albert Camus"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public void addBook(Book book) {
        if (book != null && book.isValid()) {
            books.add(book);
        }
    }

    public void deleteBook(String title) {
        if (title == null || title.trim().isEmpty()) {
            return;
        }
        
        books.removeIf(book -> 
            book.getTitle().equalsIgnoreCase(title.trim())
        );
    }

    /**
     * Obtenir le top des auteurs avec le nombre de livres
     */
    public List<AuthorStats> getTopAuthors() {
        int totalBooks = books.size();
        
        Map<String, Long> authorCounts = books.stream()
            .collect(Collectors.groupingBy(
                Book::getAuthor, 
                Collectors.counting()
            ));

        return authorCounts.entrySet().stream()
            .map(entry -> {
                int count = entry.getValue().intValue();
                double percentage = totalBooks > 0 ? (count * 100.0 / totalBooks) : 0;
                return new AuthorStats(entry.getKey(), count, percentage);
            })
            .sorted((a, b) -> Integer.compare(b.getCount(), a.getCount()))
            .limit(5)
            .collect(Collectors.toList());
    }

    /**
     * Obtenir le nombre d'auteurs uniques
     */
    public int getUniqueAuthorsCount() {
        return (int) books.stream()
            .map(Book::getAuthor)
            .distinct()
            .count();
    }
}