package org.example.services;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.BorrowRecordDto;
import org.example.model.dto.ClientBorrowDto;
import org.example.model.entities.Book;
import org.example.model.entities.BorrowRecord;
import org.example.model.entities.Client;
import org.example.repositories.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;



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


    public List<ClientBorrowDto> getBorrows() {
        List<BorrowRecord> borrows = borrowRepository.findAll();

        List<ClientBorrowDto> clientBorrowDtos = new ArrayList<>();
        clientBorrowDtos = borrows.stream().map(borrow ->
            {

                ClientBorrowDto clientBorrowDto = new ClientBorrowDto();

                clientBorrowDto.setClientFullName(borrow.getClient().getFullName());
                clientBorrowDto.setClientBirthDate(borrow.getClient().getBirthDate());

                clientBorrowDto.setBookTitle(borrow.getBook().getTitle());
                clientBorrowDto.setBookAuthor(borrow.getBook().getAuthor());
                clientBorrowDto.setBookISBN(borrow.getBook().getISBN());

                clientBorrowDto.setBorrowDate(borrow.getBorrowedAt());

                return clientBorrowDto;
            }).collect(Collectors.toList());

        return clientBorrowDtos;
    }


}
