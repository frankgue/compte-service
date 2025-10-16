package com.gkfcsolution.compteservice.entities;

import com.gkfcsolution.compteservice.enums.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Created on 2025 at 18:06
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 18:06
 */
@Projection(name = "p2", types = Compte.class)
public interface CompteProjection2 {
    double getSolde();
    TypeCompte getType();
}
