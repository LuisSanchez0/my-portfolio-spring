package com.luis.cursospringboot.portfolio.myportfoliobackend.mapper;

import com.luis.cursospringboot.portfolio.myportfoliobackend.dto.ProjectDto;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Project;

public class ProjectMapper {
    public static ProjectDto toDto(Project project ){
        if( project == null ){
            return  null;
        }
        ProjectDto projectDto = new ProjectDto();
        projectDto.setId(project.getId());
        projectDto.setTitle( project.getTitle() );
        projectDto.setDescription( project.getDescription() );
        projectDto.setImageUrl( project.getImageUrl() );
        projectDto.setProjectUrl( project.getProjectUrl() );
        projectDto.setPersonalInfoId( project.getPersonalInfoId() );

        return projectDto;
    }

    public static Project toEntity( ProjectDto projectDto ){
        if( projectDto == null ){
            return null;
        }
        Project project = new Project();
        project.setTitle( projectDto.getTitle() );
        project.setDescription( projectDto.getDescription() );
        project.setImageUrl( projectDto.getImageUrl() );
        project.setProjectUrl( projectDto.getProjectUrl());
        project.setPersonalInfoId( projectDto.getPersonalInfoId() );
        return project;
    }
}
