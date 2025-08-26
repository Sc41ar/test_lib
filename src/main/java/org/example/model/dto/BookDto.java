package org.example.model.dto;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;



/**
 * DTO for {@link org.example.model.entities.Book}
 */
@Data
@NoArgsConstructor
public class BookDto implements Serializable {



    @NotBlank(message = "constraints violation ")
    @Length(message = "constraints violation ", max = 255)
    private String title = "";
    @NotBlank(message = "constraints violation ")
    @Length(message = "constraints violation ", max = 255)
    private String author = "";
    @NotBlank(message = "constraints violation ")
    @Length(message = "constraints violation ", max = 255)
    private String ISBN = "";



}