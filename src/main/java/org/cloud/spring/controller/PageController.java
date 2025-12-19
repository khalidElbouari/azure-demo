package org.cloud.spring.controller;

import org.cloud.spring.model.AuthorStats;
import org.cloud.spring.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Contrôleur pour les pages supplémentaires
 */
@Controller
public class PageController {

    private final LibraryService libraryService;

    public PageController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/stats")
    public String stats(Model model) {
        // Calcul des statistiques
        int totalBooks = libraryService.getAllBooks().size();
        List<AuthorStats> topAuthors = libraryService.getTopAuthors();
        int uniqueAuthors = libraryService.getUniqueAuthorsCount();
        
        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("topAuthors", topAuthors);
        model.addAttribute("uniqueAuthors", uniqueAuthors);
        
        return "stats";
    }
}