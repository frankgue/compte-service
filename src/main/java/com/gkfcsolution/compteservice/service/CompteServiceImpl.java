package com.gkfcsolution.compteservice.service;

import com.gkfcsolution.compteservice.entities.Compte;
import com.gkfcsolution.compteservice.repositories.CompteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Created on 2025 at 18:22
 * File: CompteServiceImpl.java.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 18:22
 */
@Service
@Transactional
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    @Override
    public void virement(Long codeSource, Long codeDestination, double montant) {
        Compte c1 = compteRepository.findById(codeSource).get();
        Compte c2 = compteRepository.findById(codeDestination).get();

        c1.setSolde(c1.getSolde()  - montant);
        c2.setSolde(c2.getSolde() + montant);

        compteRepository.save(c1);
        compteRepository.save(c2);
    }
}
