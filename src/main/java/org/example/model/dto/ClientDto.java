package org.example.model.dto;


import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import java.io.Serializable;
import java.time.LocalDate;



/**
 * DTO for {@link org.example.model.entities.Client}
 */
@Data
public class ClientDto implements Serializable {

    private Long id;

    @NotBlank(message = "violation")
    @Length(max = 255)
    private String lastname;

    @NotNull(message = "violation")
    @Past(message = "violation")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    @NotBlank(message = "violation")
    @Length(max = 255)
    private String firstname;

    @NotBlank(message = "violation")
    @Length(max = 255)
    private String secondname;


    public String getFullName() {
        if (this.firstname != null && this.lastname != null && this.secondname != null) {
            return this.firstname + " " + this.secondname + " " + this.lastname;
        }
        else {
            return "";
        }
    }
}