package com.luis.cursospringboot.portfolio.myportfoliobackend.controller;

import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IEducationsService;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IExperiencesService;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IPersonalInfoService;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.ISkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class IndexController {


    private final IPersonalInfoService personalInfoService;
    private final IEducationsService educationsService;
    private final IExperiencesService experiencesService;
    private final ISkillService skillService;

    @GetMapping("/")
    public String showIndex(Model model){
        model.addAttribute("personalInfo", personalInfoService.findAll().getFirst() );
        model.addAttribute("experienceList", experiencesService.findAll() );
        model.addAttribute("educationList", educationsService.findAll() );
        model.addAttribute("skills", skillService.findAll() );
        return "index";
    }
}
