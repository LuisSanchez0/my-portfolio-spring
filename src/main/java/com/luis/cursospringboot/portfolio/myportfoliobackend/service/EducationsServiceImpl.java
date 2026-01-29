package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Education;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IEducationsRepository;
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
public class EducationsServiceImpl implements IEducationsService{

    private final IEducationsRepository educationRepository;
    private final Validator validator;

    @Override
    @Transactional( readOnly = true )
    public List<Education> findAll() {
        return educationRepository.findAll();
    }

    @Override
    @Transactional( readOnly = true )
    public Optional<Education> findById(Long id) {
        return educationRepository.findById(id);
    }
    @Override
    @Transactional
    public Education save(Education education) {
        BindingResult result = new BeanPropertyBindingResult( education, "education");
        validator.validate( education, result );
        if ( result.hasErrors() ){
            throw new ValidationException( result );
        }

        return educationRepository.save(education);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        System.out.println("Eliminando educación por ID: " + id + " en el servicio...");
        educationRepository.deleteById(id);
    }

    @Override
    @Transactional( readOnly = true )
    public List<Education> findEducationByPersonalInfoId(Long personalInfoId) {
        return educationRepository.findByPersonalInfoId(personalInfoId);
    }
}
