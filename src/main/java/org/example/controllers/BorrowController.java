package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.BorrowRecordDto;
import org.example.services.BookService;
import org.example.services.BorrowService;
import org.example.services.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;



@Controller
@RequestMapping("/borrow")
@RequiredArgsConstructor
class BorrowController {



    private final BorrowService borrowService;


    private final BookService bookService;

    private final ClientService clientService;

    @GetMapping
    public String showBorrowForm(Model model) {
        model.addAttribute("borrowDto", new BorrowRecordDto());
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("clients", clientService.getAllClients());
        return "borrow-book";
    }

    @PostMapping
    public String borrowBook(@Valid @ModelAttribute("borrowDto") BorrowRecordDto borrowDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("books", bookService.getAllBooks());
            model.addAttribute("clients", clientService.getAllClients());
            return "borrow-book";
        }
        borrowService.borrow(borrowDto);
        return "redirect:/borrow";
    }



}
