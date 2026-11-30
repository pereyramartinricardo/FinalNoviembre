package com.unlar.biblioexpress;

import com.unlar.biblioexpress.model.*;
import com.unlar.biblioexpress.repository.MaterialRepository;
import com.unlar.biblioexpress.repository.SocioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BiblioexpressApplication {

    public static void main(String[] args) {
        SpringApplication.run(BiblioexpressApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(MaterialRepository materialRepo, SocioRepository socioRepo) {
        return args -> {
            materialRepo.guardar(new Libro("L001", "Don Quijote", true, "Miguel de Cervantes"));
            materialRepo.guardar(new Libro("L002", "Noches blancas", true, "Fiodor Dostoyevski"));
            materialRepo.guardar(new Revista("R001", "Batman", true, 245));

            socioRepo.guardar(new SocioRegular(1, "Juan Perez", "35111222"));
            socioRepo.guardar(new SocioPremium(2, "Martin Pereyra", "40775431"));
            socioRepo.guardar(new SocioRegular(3, "Juan Perez", "35111222"));
        };
    }
}
