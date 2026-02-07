package com.luis.cursospringboot.portfolio.myportfoliobackend.rest;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Skill;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.ISkillService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/api/skill")
public class SkillRestController {

    private final ISkillService skillService;

    @GetMapping("/all")
    public List<Skill> getAllSkills(){
        return skillService.findAll();
    }

    @GetMapping("/{id}")
    public Skill getSkillById( @PathVariable Long id ){
        Optional<Skill> info = skillService.findById(id);
        if (info.isPresent()) {
            return info.get();
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Skill no disponible en ID: " + id
        );
    }

    @GetMapping("/personal-info/{id}")
    public List<Skill> findSkilllsByPersonalInfoId( @PathVariable("id") Long personalInfoId ){
        return skillService.findByPersonalInfoId( personalInfoId );
    }

    @PostMapping
    public ResponseEntity<Skill> createSkill(@RequestBody Skill skill){
        Skill newSkill = skillService.save( skill );
        return new ResponseEntity<>(newSkill, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Skill update ( @PathVariable Long id, @RequestBody Skill skill){
        skill.setId( id );
        return skillService.save( skill );
    }

    @DeleteMapping("/{id}")
    public void delete ( @PathVariable Long id ){
        skillService.deleteById( id );
    }
}
