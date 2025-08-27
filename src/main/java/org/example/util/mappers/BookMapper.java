package org.example.util.mappers;


import org.example.model.dto.BookDto;
import org.example.model.entities.Book;
import org.springframework.stereotype.Component;



@Component
public class BookMapper {

    public BookDto toDto(Book book) {
        if (book == null) return null;

        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setISBN(book.getISBN());
        return dto;
    }

    public Book toEntity(BookDto dto) {
        if (dto == null) return null;

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setISBN(dto.getISBN());
        return book;
    }



}
