package com.example.etudiants_api.repository;

import com.example.etudiants_api.entity.Departement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartementRepository extends JpaRepository<Departement, Long> {
}