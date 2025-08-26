package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.BookDto;
import org.example.services.BookService;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;



@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
class BookController {



    private final BookService bookService;

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("bookDto", new BookDto());
        return "add-book";
    }

    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute("bookDto") BookDto bookDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "add-book";
        }
        bookService.addBook(bookDto);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model) {
        BookDto bookDto = bookService.getBookById(id)
                .orElse(new BookDto());
        model.addAttribute("bookDto", bookDto);
        return "edit-book";
    }

    @PatchMapping("/edit/{id}")
    public String editBook(@PathVariable Long id,
            @Valid @ModelAttribute("bookDto") BookDto bookDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "edit-book";
        }
        bookService.updateBook(bookDto, id);
        return "redirect:/books";
    }

}
