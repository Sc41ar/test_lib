package org.example.model.dto;


import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.io.Serializable;



/**
 * DTO for {@link org.example.model.entities.BorrowRecord}
 */
@Data

public class BorrowRecordDto implements Serializable {



    @NotNull(message = "id must be not null")
    @Positive(message = "id must be positive")
    private Long bookId;

    @NotNull(message = "id must be not null")
    @Positive(message = "id must be positive")
    private Long clientId;



}