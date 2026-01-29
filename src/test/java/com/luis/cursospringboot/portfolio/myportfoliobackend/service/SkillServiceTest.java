package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Skill;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.ISkillRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
//! Cada vez que se realiza una prueba regresa la DB a su estado inicial
@DirtiesContext( classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class SkillServiceTest {
    @Autowired
    private ISkillService skillService;
    @Autowired
    private ISkillRepository skillRepository;

    @Test
    void testSaveValidSkill(){
        Skill validSkill = new Skill( null, "Java", 90, "fab fa-java", 1L);
        Skill savedSkill = skillService.save( validSkill );

        assertNotNull( savedSkill.getId(), "EL objeto guarado debe tener un ID asignado");
        assertNotNull( skillRepository.findById( savedSkill.getId()).orElse( null ), "El objeto guardado debe existir en la base de datos");
    }

    @Test
    void testSaveInvalidSkill(){
        Skill invalidSkill = new Skill( null, "", 90, "fab fa-java", 1L);

        assertThrows( ValidationException.class, () -> skillService.save( invalidSkill),
                "Debe lanzarse un ValidationException cuando el nombre de la skill este vacío");
    }
}
