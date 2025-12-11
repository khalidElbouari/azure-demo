package org.cloud.spring.controller;

import org.cloud.spring.model.Book;
import org.cloud.spring.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookController {

    private final LibraryService libraryService;

    public BookController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("books", libraryService.getAllBooks());
        model.addAttribute("newBook", new Book());
        return "books";
    }

    @PostMapping("/add")
    public String addBook(Book book) {
        libraryService.addBook(book);
        return "redirect:/";
    }

    @PostMapping("/delete")
    public String deleteBook(@RequestParam("title") String title) {
        libraryService.deleteBook(title);
        return "redirect:/";
    }
}
