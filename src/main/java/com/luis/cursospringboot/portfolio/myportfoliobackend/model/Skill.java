package com.luis.cursospringboot.portfolio.myportfoliobackend.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Skill {
    private Long id;

    @NotBlank( message = "El porcentaje no puede estar vacío" )
    private String name;

    @NotNull( message = "El porcentaje no puede ser nulo")
    @Min( value = 0, message = "El porcentaje no pueden ser negativos")
    @Max( value = 100, message = "El porcentaje no pueden ser mayor a 100")
    private Integer levelPercentage;

    @NotBlank( message = "El icon class no puede ser negativo" )
    private String iconClass;

    private Long personalInfoId;
}
