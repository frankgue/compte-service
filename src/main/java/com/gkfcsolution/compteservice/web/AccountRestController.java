package com.gkfcsolution.compteservice.web;

import com.gkfcsolution.compteservice.dto.VirementRequestDTO;
import com.gkfcsolution.compteservice.service.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created on 2025 at 20:30
 * File: null.java
 * Project: compte-service
 *
 * @author Frank GUEKENG
 * @date 15/10/2025
 * @time 20:30
 */
@RestController
@RequiredArgsConstructor
public class AccountRestController {
    private final CompteService compteService;

    @PutMapping(path = "/comptes/virement")
    public void virement(@RequestBody VirementRequestDTO virement){
        compteService.virement(virement.getCodeSource(), virement.getCodeDestination(), virement.getMontant());
    }
}
