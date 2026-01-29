package com.luis.cursospringboot.portfolio.myportfoliobackend.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalInfo {
    private Long id;

    @NotBlank( message = "El nombre no puede estar vacío" )
    private String firstName;

    @NotBlank( message = "El apellido no puede estar vacío" )
    private String lastName;

    @NotBlank( message = "El titulo no puede estar vacío" )
    private String title;

    @NotBlank( message = "La descripción del perfil no puede estar vacío" )
    private String profileDescription;

    @NotBlank( message = "La imágen de perfil puede estar vacío" )
    private String profileImageUrl;

    @Min( value = 0, message = "Los años de experiencia no pueden ser negativos")
    private Integer yearsOfExperience;

    @Email( message = "El email no es valido")
    private String email;

    @NotBlank( message = "El número de teléfono no puede estar vacío" )
    private String phone;

    @URL( message = "El link de LinkedIn puede estar vacío" )
    private String linkedinUrl;

    @URL( message = "El link de GitHub puede estar vacío" )
    private String githubUrl;
}
