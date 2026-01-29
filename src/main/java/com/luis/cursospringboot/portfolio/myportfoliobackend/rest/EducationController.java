package com.luis.cursospringboot.portfolio.myportfoliobackend.rest;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.Education;
import com.luis.cursospringboot.portfolio.myportfoliobackend.model.PersonalInfo;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IEducationsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/education")
public class EducationController {

    private final IEducationsService educationsService;

    @GetMapping("/all")
    public List<Education> getAllEducation(){
        return educationsService.findAll();
    }

    @GetMapping("/{id}")
    public Education getEducationById( @PathVariable Long id ){
        Optional<Education> education = educationsService.findById(id);
        if (education.isPresent()) {
            return education.get();
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Educación no disponible en ID: " + id
        );
    }

    @PostMapping
    public ResponseEntity<Education> createEducation( @RequestBody Education education ){
        Education newEducation = educationsService.save( education );
        return new ResponseEntity<>(newEducation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Education update ( @PathVariable Long id, @RequestBody Education education){
        education.setId( id );
        return educationsService.save( education );
    }

    @DeleteMapping("/{id}")
    public void delete( @PathVariable Long id ){
        educationsService.deleteById( id );
    }

}
