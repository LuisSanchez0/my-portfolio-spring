package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Education;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IEducationsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@DirtiesContext( classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class EducationServiceTest {
    @Autowired
    private IEducationsService educationsService;
    @Autowired
    private IEducationsRepository educationsRepository;

    @Test
    void testSaveValidSkill(){
        Education validEducation = new Education(null, "Ingeniería de Software", "Universidad de XYZ", LocalDate.of(2015, 3, 1), LocalDate.of(2020, 12, 15), "Descripción", 1L);
        Education savedEducation = educationsService.save( validEducation );

        assertNotNull( savedEducation.getId(), "EL objeto guarado debe tener un ID asignado");
        assertNotNull( educationsRepository.findById( savedEducation.getId()).orElse( null ), "El objeto guardado debe existir en la base de datos");
    }

    @Test
    void testSaveInvalidSkill(){
        Education invalidEducation = new Education(null, "Ingeniería de Software", "", LocalDate.of(2015, 3, 1), LocalDate.of(2020, 12, 15), "Descripción", 1L);

        assertThrows( ValidationException.class, () -> educationsService.save( invalidEducation),
                "Debe lanzarse un ValidationException cuando el nombre de la institución este vacío");
    }
}
