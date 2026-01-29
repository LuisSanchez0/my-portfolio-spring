package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.exception.ValidationException;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Skill;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.ISkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements ISkillService{

    private final ISkillRepository skillRepository;
    private final Validator validator;

    @Override
    @Transactional
    public Skill save(Skill skill) {
        BindingResult result = new BeanPropertyBindingResult( skill, "skill");

        validator.validate( skill, result );
        if ( result.hasErrors() ){
            throw new ValidationException( result );
        }
        return skillRepository.save(skill);
    }

    @Override
    @Transactional( readOnly = true )
    public Optional<Skill> findById(Long id) {
        return skillRepository.findById( id );
    }

    @Override
    @Transactional( readOnly = true )
    public List<Skill> findAll() {
        return skillRepository.findAll();
    }

    @Override
    @Transactional( readOnly = true )
    public List<Skill> findByPersonalInfoId(Long personalInfoId) {
        return skillRepository.findByPersonalInfoId( personalInfoId );
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        skillRepository.deleteById( id );
    }
}
