package org.example.model.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;



@Entity
@Table(name = "clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Client {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(name = "firstname")
    private String firstname;

    @Column(name = "secondname")
    private String secondname;

    @Column(name = "lastname")
    private String lastname;

    @Column(name = "birthdate")
    private LocalDate birthDate;



    @OneToMany(mappedBy = "client", orphanRemoval = true,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE},
            fetch = FetchType.LAZY)
    private Set<BorrowRecord> borrowRecords = new LinkedHashSet<>();


    public String getFullName() {
        if (this.firstname != null && this.lastname != null && this.secondname != null) {
            return this.firstname + " " + this.secondname + " " + this.lastname;
        }
        else {
            return "";
        }
    }

}
