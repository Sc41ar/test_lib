package org.example.model.dto;


import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PastOrPresent;
import java.io.Serializable;
import java.time.LocalDate;



/**
 * DTO for {@link org.example.model.entities.Client}
 */
@Data
public class ClientDto implements Serializable {



    @NotBlank(message = "violation")
    @Length(max = 255)
    private String lastname;

    @NotNull(message = "violation")
    @PastOrPresent(message = "violation")
    private LocalDate birthDate;

    @NotBlank(message = "violation")
    @Length(max = 255)
    private String firstname;

    @NotBlank(message = "violation")
    @Length(max = 255)
    private String secondname;



}