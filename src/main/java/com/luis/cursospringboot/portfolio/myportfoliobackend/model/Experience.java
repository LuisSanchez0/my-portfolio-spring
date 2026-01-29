package com.luis.cursospringboot.portfolio.myportfoliobackend.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Experience {
    private Long id;

    @NotBlank( message = "El titulo del trabajo no puede ser vacio")
    private String jobTitle;

    @NotBlank( message = "El nombre de la compañia no puede ser vacio")
    private String companyName;

    @NotNull( message = "La fecha de inicio no puede ser nula" )
    @PastOrPresent( message = "La fecha de inicio no puede ser futura a la actual")
    private LocalDate startDate;

    @PastOrPresent( message = "La fecha de fin no puede ser superior a la actual")
    private LocalDate endDate;

    @NotBlank( message = "La descripción no puede ser vacia")
    private String description;

    private Long personalInfoId;
}
