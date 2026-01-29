package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.PersonalInfo;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IPersonalInfoRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.PropertyEditorRegistry;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.*;

import java.beans.PropertyEditor;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonalInfoServiceImpl implements IPersonalInfoService{

    private final IPersonalInfoRepository personalInfoRepository;
    private final Validator validator;
    @Override
    @Transactional
    public PersonalInfo save(PersonalInfo personalInfo) {
        BindingResult result = new BeanPropertyBindingResult( personalInfo, "personalInfo");
        validator.validate( personalInfo, result );
        if ( result.hasErrors() ){
            throw new ValidationException( result );
        }
        return personalInfoRepository.save( personalInfo );
    }

    @Override
    @Transactional( readOnly = true )
    public Optional<PersonalInfo> findById(Long id) {
        return personalInfoRepository.findById( id );
    }

    @Override
    @Transactional( readOnly = true )
    public List<PersonalInfo> findAll() {
        return personalInfoRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        personalInfoRepository.deleteById( id );
    }
}
