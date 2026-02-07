package com.luis.cursospringboot.portfolio.myportfoliobackend.rest;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Experience;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IExperiencesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/experience")
public class ExperienceRestController {

    private final IExperiencesService experiencesService;

    @GetMapping("/all")
    public List<Experience> getAllExperience(){
        return experiencesService.findAll();
    }

    @GetMapping("/{id}")
    public Experience getExperienceById( @PathVariable Long id ){
        Optional<Experience> experience = experiencesService.findById(id);
        if (experience.isPresent()) {
            return experience.get();
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Experiencia no disponible en ID: " + id
        );
    }

    @PostMapping
    public ResponseEntity<Experience> createExperience(@RequestBody Experience experience ){
        Experience newExperience = experiencesService.save( experience );
        return new ResponseEntity<>(newExperience, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Experience update ( @PathVariable Long id, @RequestBody Experience experience){
        experience.setId( id );
        return experiencesService.save( experience );
    }

    @DeleteMapping("/{id}")
    public void delete( @PathVariable Long id ){
        experiencesService.deleteById( id );
    }
}
