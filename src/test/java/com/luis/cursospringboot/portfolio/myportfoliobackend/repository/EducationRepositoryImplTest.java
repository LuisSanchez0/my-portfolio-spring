package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Education;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Skill;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.EducationsServiceImpl;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.SkillServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith( MockitoExtension.class )
class EducationRepositoryImplTest {

    @Mock
    private IEducationsRepository educationRepository;

    @Mock
    private Validator validator;

    @InjectMocks
    private EducationsServiceImpl educationService;

    @Test
    void testFindAllReturnsListOfEducations() {
        //!Etapa de preparación
        List<Education> mockEducations = Arrays.asList(
                new Education(),
                new Education()
        );
        when( educationRepository.findAll() ).thenReturn( mockEducations );

        //!Etapa de acción
        List<Education> educations = educationService.findAll();

        //!Assert
        assertNotNull( educations );
        assertEquals( 2, educations.size() );
        verify( educationRepository, times( 1 )).findAll();
    }

    @Test
    void testFindByIdReturnsEducationWhenFound(){
        Long id = 1L;
        Education educationMock = new Education();
        when( educationService.findById( id ) ).thenReturn(Optional.of( educationMock ));

        Optional<Education> educationOptional = educationService.findById( id );

        assertTrue( educationOptional.isPresent() );
        assertEquals( educationMock, educationOptional.get() );
        verify( educationRepository, times( 1 )).findById( id );
    }

    @Test
    void testSaveEducationThrowsExceptionWhenInvalid(){
        Education invalidEducation = new Education();
        //!Es una expresion lamda que va simular ese error
        doAnswer( invocationOnMock -> {
            //!Le estamos agrendo una validación al result y no devuelva nada
            BindingResult result = invocationOnMock.getArgument( 1 );
            result.rejectValue( "degree", "NotBlank", "El degree no puede tener un valor en blanco");
            return null;
        }).when( validator ).validate( any( Education.class ), any( BindingResult.class ) );

        //!Etapa de acción
        assertThrows( ValidationException.class, () -> educationService.save( invalidEducation ),
                "Debe lanzarse un ValidationException si el objeto no es válido");

        verify( educationRepository, never()).save( any( Education.class ) );
    }

    @Test
    void testSaveEducationSavesValidEducation(){
        //!Preparación
        Education validEducation = new Education(null, "Ingeniería en Sistemas", "UTN", LocalDate.of(2015, 3, 1), LocalDate.of(2020, 12, 1), "Descripción de la carrera", 1L);
        when( educationRepository.save( any( Education.class ))).thenReturn( validEducation );

        //!Simulamos exito en las validaciones
        doNothing().when( validator ).validate( any(Education.class), any( BindingResult.class) );
        //! Acción
        Education savedEducation = educationService.save( validEducation );

        //!Verificación
        assertNotNull( savedEducation );
        verify( educationRepository, times(1 )).save(( validEducation ));
    }
}