package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.ClientDto;
import org.example.services.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;



@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {



    private final ClientService clientService;

    @GetMapping
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "clients";
    }

    @GetMapping("/add")
    public String showAddClientForm(Model model) {
        model.addAttribute("clientDto", new ClientDto());
        return "add-client";
    }

    @PostMapping("/add")
    public String addClient(@Valid @ModelAttribute("clientDto") ClientDto clientDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "add-client";
        }
        clientService.addClient(clientDto);
        return "redirect:/clients";
    }

    @GetMapping("/edit/{id}")
    public String showEditClientForm(@PathVariable Long id, Model model) {
        ClientDto clientDto = clientService.getClientById(id)
                .orElse(new ClientDto());
        model.addAttribute("clientDto", clientDto);
        return "edit-client";
    }

    @PostMapping("/edit/{id}")
    public String editClient(@PathVariable Long id,
            @Valid @ModelAttribute("clientDto") ClientDto clientDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "edit-client";
        }
        clientService.updateClient(clientDto, id);
        return "redirect:/clients";
    }



}
