package com.gkfcsolution.compteservice.entities;

import org.springframework.data.rest.core.config.Projection;

/**
 * Created on 2025 at 17:58
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 17:58
 */
@Projection(name = "p1", types = Compte.class)
public interface CompteProjection1 {
    Long getCode();
    double getSolde();
}
