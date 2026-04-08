package com.example.etudiants_api.service;

import com.example.etudiants_api.entity.Departement;
import com.example.etudiants_api.repository.DepartementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartementService {

    private final DepartementRepository repository;

    // 🔹 GET ALL
    @Cacheable(value = "departements")
    public List<Departement> getAll() {
        return repository.findAll();
    }

    // 🔹 GET BY ID
    @Cacheable(value = "departements", key = "#id")
    public Departement getById(Long id) {
        Optional<Departement> d = repository.findById(id);
        return d.orElse(null);
    }

    // 🔹 CREATE
    @CacheEvict(value = "departements", allEntries = true)
    public Departement create(Departement d) {
        return repository.save(d);
    }

    // 🔹 UPDATE
    @CacheEvict(value = "departements", allEntries = true)
    public Departement update(Long id, Departement d) {
        Optional<Departement> optional = repository.findById(id);
        if (optional.isEmpty()) return null;

        Departement existing = optional.get();
        existing.setNom(d.getNom());

        return repository.save(existing);
    }

    // 🔹 DELETE
    @CacheEvict(value = "departements", allEntries = true)
    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}