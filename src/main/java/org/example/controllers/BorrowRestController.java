package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.ClientBorrowDto;
import org.example.services.BorrowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;



@RestController
@RequestMapping("/borrow")
@RequiredArgsConstructor
class BorrowRestController {



    private final BorrowService borrowService;

    @GetMapping("/client/list")
    public ResponseEntity<List<ClientBorrowDto>> getClientList() {
        return ResponseEntity.ok(borrowService.getBorrows());
    }



}
