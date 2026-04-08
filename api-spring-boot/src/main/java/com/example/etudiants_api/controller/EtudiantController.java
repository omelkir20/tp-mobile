package com.example.etudiants_api.controller;

import com.example.etudiants_api.entity.Etudiant;
import com.example.etudiants_api.service.EtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EtudiantController {

    private final EtudiantService service;

    @Operation(summary = "Récupérer tous les étudiants")
    @ApiResponse(responseCode = "200", description = "Liste des étudiants récupérée")
    @GetMapping
    public List<Etudiant> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Récupérer un étudiant par ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Étudiant trouvé"),
            @ApiResponse(responseCode = "404", description = "Étudiant non trouvé")
    })
    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @Operation(summary = "Créer un étudiant")
    @ApiResponse(responseCode = "201", description = "Étudiant créé")
    @PostMapping
    public Etudiant create(@RequestBody Etudiant e) {
        return service.create(e);
    }

    @Operation(summary = "Mettre à jour un étudiant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Étudiant mis à jour"),
            @ApiResponse(responseCode = "404", description = "Étudiant non trouvé")
    })
    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e) {
        return service.update(id, e);
    }

    @Operation(summary = "Supprimer un étudiant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Étudiant supprimé"),
            @ApiResponse(responseCode = "404", description = "Étudiant non trouvé")
    })
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}