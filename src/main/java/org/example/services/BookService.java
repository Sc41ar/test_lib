package org.example.services;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.BookDto;
import org.example.model.entities.Book;
import org.example.repositories.BookRepository;
import org.example.util.mappers.BookMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
public class BookService {



    private final BookMapper bookMapper;

    private final BookRepository bookRepository;


    @Transactional
    public BookDto addBook(BookDto bookDto) {

        Book book = bookRepository.save(bookMapper.toEntity(bookDto));
        return bookMapper.toDto(book);
    }

    public List<BookDto> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream().map(bookMapper::toDto).collect(Collectors.toList());
    }

    public void updateBook(BookDto bookDto, Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }

        Book book = bookRepository.findById(id).orElse(bookMapper.toEntity(bookDto));
        book.setAuthor(bookDto.getAuthor());
        book.setTitle(bookDto.getTitle());
        book.setISBN(bookDto.getISBN());

        book = bookRepository.save(book);

        bookMapper.toDto(book);
    }

    public Book getBookEntityById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }



    public Optional<BookDto> getBookById(Long id) {
        return bookRepository.findById(id).map(bookMapper::toDto);
    }



}
