package com.luis.cursospringboot.portfolio.myportfoliobackend.rest;

import com.luis.cursospringboot.portfolio.myportfoliobackend.model.PersonalInfo;
import com.luis.cursospringboot.portfolio.myportfoliobackend.repository.IPersonalInfoRepository;
import com.luis.cursospringboot.portfolio.myportfoliobackend.service.IPersonalInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/test-personal-info")
public class PersonalInfoTestController {

    private final IPersonalInfoService personalInfoService;

    @GetMapping("/all")
    public List<PersonalInfo> getAllPersonalInfo(){
        return personalInfoService.findAll();
    }

    @GetMapping("/{id}")
    public PersonalInfo getPersonalInfoById( @PathVariable Long id ){
        Optional<PersonalInfo> info = personalInfoService.findById(id);
        if (info.isPresent()) {
            return info.get();
        }
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Información personal no disponible en ID: " + id
        );
    }

    @PostMapping
    public ResponseEntity<PersonalInfo> createPersonalInfo( @RequestBody PersonalInfo personalInfo){
        PersonalInfo newPersonalInfo = personalInfoService.save( personalInfo );
        return new ResponseEntity<>(newPersonalInfo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public PersonalInfo update ( @PathVariable Long id, @RequestBody PersonalInfo personalinfo){
        personalinfo.setId( id );
        return personalInfoService.save( personalinfo );
    }

    @DeleteMapping("/{id}")
    public void delete( @PathVariable Long id ){
        personalInfoService.deleteById( id );
    }

}
