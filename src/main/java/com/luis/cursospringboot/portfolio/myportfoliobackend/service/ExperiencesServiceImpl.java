package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Experience;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IExperiencesRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class ExperiencesServiceImpl implements IExperiencesService{
    private final IExperiencesRepository experienceRepository;
    private final Validator validator;

    @Override
    @Transactional( readOnly = true )
    public List<Experience> findAll() {
        return experienceRepository.findAll();
    }

    @Override
    @Transactional( readOnly = true )
    public Optional<Experience> findById(Long id) {
        return experienceRepository.findById(id);
    }

    @Override
    @Transactional
    public Experience save(Experience experience) {
        BindingResult result = new BeanPropertyBindingResult( experience, "education");
        validator.validate( experience, result );
        if ( result.hasErrors() ){
            throw new ValidationException( result );
        }
        return experienceRepository.save(experience);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        System.out.println("Eliminando experiencia por ID: " + id + " en el servicio...");
        experienceRepository.deleteById(id);
    }

    @Override
    @Transactional( readOnly = true )
    public List<Experience> findExperienceByPersonalInfoId(Long personalInfoId) {
        return experienceRepository.findByPersonalInfoId(personalInfoId);
    }
}
