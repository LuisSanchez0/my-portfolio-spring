package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Project;

import java.util.List;

public interface IProjectService {
    List<Project> findAll();
    Project save( Project project );
}
