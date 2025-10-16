package com.gkfcsolution.compteservice.web;

import com.gkfcsolution.compteservice.entities.Compte;
import com.gkfcsolution.compteservice.repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Created on 2025 at 16:07
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 16:07
 */
//@RestController
@RequiredArgsConstructor
public class CompteRestController {

    private final CompteRepository compteRepository;

    @GetMapping(path = "/comptes")
    public List<Compte> listComptes(){
        return compteRepository.findAll();
    }

    @GetMapping(path = "/comptes/{id}")
    public Compte getCompte(@PathVariable(name = "id") Long code){
        return compteRepository.findById(code).get();
    }

    @PostMapping(path = "/comptes")
    public Compte save(@RequestBody Compte compte){
        return compteRepository.save(compte);
    }

    @PutMapping(path = "/comptes/{code}")
    public Compte update(@PathVariable Long code, @RequestBody Compte compte){
        compte.setCode(code);
        return compteRepository.save(compte);
    }

    @DeleteMapping(path = "/comptes/{code}")
    public void delete(@PathVariable Long code){
        compteRepository.deleteById(code);
    }
}
