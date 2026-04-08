package com.example.etudiants_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EtudiantRepository etudiantRepo;
    private final DepartementRepository departementRepo;

    public DataInitializer(EtudiantRepository etudiantRepo, DepartementRepository departementRepo) {
        this.etudiantRepo = etudiantRepo;
        this.departementRepo = departementRepo;
    }

    @Override
    public void run(String... args) {

        // إنشاء départements إذا ما فماش
        if (departementRepo.count() == 0) {

            Departement d1 = departementRepo.save(
                    new Departement(null, "Informatique")
            );

            Departement d2 = departementRepo.save(
                    new Departement(null, "Mathématiques")
            );

            // إنشاء étudiants مربوطين بالـ département
            etudiantRepo.save(new Etudiant(
                    null,
                    "12345678",
                    "Ali Ben Salah",
                    LocalDate.of(2000, 3, 15),
                    "ali@mail.com",
                    2018,
                    d1
            ));

            etudiantRepo.save(new Etudiant(
                    null,
                    "23456789",
                    "Sana Trabelsi",
                    LocalDate.of(2001, 7, 22),
                    "sana@mail.com",
                    2019,
                    d2
            ));
        }
    }
}