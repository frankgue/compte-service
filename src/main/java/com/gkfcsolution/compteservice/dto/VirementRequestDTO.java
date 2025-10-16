package com.gkfcsolution.compteservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Created on 2025 at 20:32
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 20:32
 */
@Data
@AllArgsConstructor
@Builder
public class VirementRequestDTO {
    private Long codeSource;
    private Long codeDestination;
    private double montant;
}
