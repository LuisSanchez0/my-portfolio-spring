package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Education;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IEducationsRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EducationsServiceImpl implements IEducationsService{

    private final IEducationsRepository educationRepository;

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
        return educationRepository.save(education);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        educationRepository.deleteById(id);
    }

    @Override
    @Transactional( readOnly = true )
    public List<Education> findEducationByPersonalInfoId(Long personalInfoId) {
        return educationRepository.findByPersonalInfoId(personalInfoId);
    }
}
