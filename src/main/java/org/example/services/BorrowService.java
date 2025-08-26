package org.example.services;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.BorrowRecordDto;
import org.example.model.entities.Book;
import org.example.model.entities.BorrowRecord;
import org.example.model.entities.Client;
import org.example.repositories.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;



@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRecordRepository borrowRepository;

    private final BookService bookService;

    private final ClientService clientService;

    public List<BorrowRecord> getAllBorrows() {
        return borrowRepository.findAll();
    }

    @Transactional
    public BorrowRecord borrow(BorrowRecordDto borrowDto) {
        BorrowRecord borrowRecord = new BorrowRecord();

        Book book = bookService.getBookEntityById(borrowDto.getBookId());
        Client client = clientService.getClientEntityById(borrowDto.getClientId());

        borrowRecord.setBook(book);
        borrowRecord.setClient(client);

        return borrowRepository.save(borrowRecord);
    }


}
