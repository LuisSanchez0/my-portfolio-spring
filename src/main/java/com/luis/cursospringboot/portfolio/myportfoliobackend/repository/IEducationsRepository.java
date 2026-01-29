package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Education;

import java.util.List;
import java.util.Optional;

public interface IEducationsRepository {
    Education save(Education education);
    Optional<Education> findById(Long id);
    List<Education> findAll();
    void deleteById(Long id);
    List<Education> findByPersonalInfoId(Long personalInfoId);
}
