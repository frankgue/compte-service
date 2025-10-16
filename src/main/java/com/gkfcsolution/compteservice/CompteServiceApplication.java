package com.gkfcsolution.compteservice;

import com.gkfcsolution.compteservice.entities.Compte;
import com.gkfcsolution.compteservice.enums.TypeCompte;
import com.gkfcsolution.compteservice.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class CompteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompteServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(Compte.builder()
                    .solde(98000)
                    .dateCreation(new Date())
                    .type(TypeCompte.COURANT)
                    .build());
            compteRepository.save(Compte.builder()
                    .solde(12000)
                    .dateCreation(new Date())
                    .type(TypeCompte.EPARGNE)
                    .build());
            compteRepository.save(Compte.builder()
                    .solde(2100)
                    .dateCreation(new Date())
                    .type(TypeCompte.COURANT)
                    .build());

			compteRepository.findAll().forEach(compte -> {
				System.out.println("compte Type = " + compte.getType());
				System.out.println("compte Solde = " + compte.getSolde());
			});
        };
    }
}
