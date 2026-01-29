package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.PersonalInfo;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Skill;

import java.util.List;
import java.util.Optional;

public interface ISkillRepository {
    Skill save(Skill skill);

    Optional<Skill> findById(Long id);

    List<Skill> findAll();

    List<Skill> findByPersonalInfoId(Long personalInfoId);

    void deleteById(Long id);
}
