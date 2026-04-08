package com.example.etudiants_api.controller;

import com.example.etudiants_api.entity.Departement;
import com.example.etudiants_api.service.DepartementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departements")
@RequiredArgsConstructor
@CrossOrigin("*")
@Tag(name = "Départements", description = "API de gestion des départements")
public class DepartementController {

    private final DepartementService service;

    @Operation(summary = "Lister tous les départements")
    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
    @GetMapping
    public List<Departement> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Récupérer un département par ID")
    @ApiResponse(responseCode = "200", description = "Département trouvé")
    @ApiResponse(responseCode = "404", description = "Département non trouvé")
    @GetMapping("/{id}")
    public ResponseEntity<Departement> getById(@PathVariable Long id) {
        Departement d = service.getById(id);
        if (d == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(d);
    }

    @Operation(summary = "Créer un département")
    @ApiResponse(responseCode = "201", description = "Département créé")
    @PostMapping
    public ResponseEntity<Departement> create(@RequestBody Departement d) {
        Departement saved = service.create(d);
        return ResponseEntity.status(201).body(saved);
    }

    @Operation(summary = "Mettre à jour un département")
    @ApiResponse(responseCode = "200", description = "Département mis à jour")
    @ApiResponse(responseCode = "404", description = "Département non trouvé")
    @PutMapping("/{id}")
    public ResponseEntity<Departement> update(@PathVariable Long id, @RequestBody Departement d) {
        Departement updated = service.update(id, d);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Supprimer un département")
    @ApiResponse(responseCode = "204", description = "Département supprimé")
    @ApiResponse(responseCode = "404", description = "Département non trouvé")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (!deleted) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}