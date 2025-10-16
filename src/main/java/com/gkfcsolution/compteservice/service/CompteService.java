package com.gkfcsolution.compteservice.service;

/**
 * Created on 2025 at 18:21
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 18:21
 */
public interface CompteService {
    void virement(Long codeSource, Long codeDestination, double montant);
}
