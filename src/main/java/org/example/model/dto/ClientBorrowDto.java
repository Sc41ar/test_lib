package org.example.model.dto;


import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;



@Data
@NoArgsConstructor
public class ClientBorrowDto {



    private String clientFullName;

    private LocalDate clientBirthDate;

    private String bookTitle;

    private String bookAuthor;

    private String bookISBN;

    private LocalDateTime borrowDate;



}
