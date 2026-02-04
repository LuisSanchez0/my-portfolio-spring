package com.luis.cursospringboot.portfolio.myportfoliobackend.service;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Project;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements IProjectService{

    private final IProjectRepository projectRepository;

    @Override
    @Transactional( readOnly = true )
    public List<Project> findAll() {
        return  projectRepository.findAll();
    }

    @Override
    @Transactional
    public Project save(Project project) {
        return projectRepository.save( project );
    }
}
