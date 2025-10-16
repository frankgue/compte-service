package com.gkfcsolution.compteservice.repositories;

import com.gkfcsolution.compteservice.entities.Compte;
import com.gkfcsolution.compteservice.enums.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

/**
 * Created on 2025 at 15:48
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 15:48
 */
@RepositoryRestResource
public interface CompteRepository extends JpaRepository<Compte, Long> {
    @RestResource(path = "/byType")
    List<Compte> findByType(@Param(value="type") TypeCompte typeCompte);
}
