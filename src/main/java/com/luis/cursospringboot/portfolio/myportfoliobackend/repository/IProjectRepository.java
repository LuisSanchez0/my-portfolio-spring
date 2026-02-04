package com.luis.cursospringboot.portfolio.myportfoliobackend.repository;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Project;

import java.util.List;
import java.util.Optional;

public interface IProjectRepository {
    List<Project> findAll();
    Optional<Project> findById(Long id);
    Project save( Project project );
    void deleteById( Long id );
}
