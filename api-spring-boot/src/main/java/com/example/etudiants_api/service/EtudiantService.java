package com.example.etudiants_api.service;

import com.example.etudiants_api.dto.EtudiantDTO;
import com.example.etudiants_api.entity.Etudiant;
import com.example.etudiants_api.repository.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository repository;

    // 🔹 GET ALL (Cache)
    @Cacheable(value = "etudiants")
    public List<EtudiantDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 🔹 GET BY ID (Cache)
    @Cacheable(value = "etudiants", key = "#id")
    public EtudiantDTO findById(Long id) {
        Optional<Etudiant> etudiant = repository.findById(id);
        return etudiant.map(this::toDTO).orElse(null);
    }

    // 🔹 CREATE (Invalidate cache)
    @CacheEvict(value = "etudiants", allEntries = true)
    public EtudiantDTO save(EtudiantDTO dto) {
        Etudiant e = toEntity(dto);
        Etudiant saved = repository.save(e);
        return toDTO(saved);
    }

    // 🔹 UPDATE (Invalidate cache)
    @CacheEvict(value = "etudiants", allEntries = true)
    public EtudiantDTO update(Long id, EtudiantDTO dto) {
        Optional<Etudiant> optional = repository.findById(id);
        if (optional.isEmpty()) return null;

        Etudiant e = optional.get();
        e.setNom(dto.getNom());
        e.setCin(dto.getCin());
        e.setDateNaissance(dto.getDateNaissance());

        Etudiant updated = repository.save(e);
        return toDTO(updated);
    }

    // 🔹 DELETE (Invalidate cache)
    @CacheEvict(value = "etudiants", allEntries = true)
    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    // ===== Mapping =====
    private EtudiantDTO toDTO(Etudiant e) {
        return new EtudiantDTO(
                e.getId(),
                e.getCin(),
                e.getNom(),
                e.getDateNaissance()
        );
    }

    private Etudiant toEntity(EtudiantDTO dto) {
        Etudiant e = new Etudiant();
        e.setCin(dto.getCin());
        e.setNom(dto.getNom());
        e.setDateNaissance(dto.getDateNaissance());
        return e;
    }
}