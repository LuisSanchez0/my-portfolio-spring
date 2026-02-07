package com.luis.cursospringboot.portfolio.myportfoliobackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EducationDto {
    private Long id;

    @NotBlank( message = "El degree no puede tener un valor en blanco")
    private String degree;

    @NotBlank( message = "La institución no puede tener un valor en blanco")
    private String institution;

    @NotNull( message = "La fecha de inicio no puede ser nula")
    @PastOrPresent( message = "La fecha de inicio no puede sre futura")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @PastOrPresent(message = "La fecha de fin no puede ser futura")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @NotBlank( message = "La descripción no puede tener un valor en blanco")
    private String description;

    private  Long personalInfoId;
}