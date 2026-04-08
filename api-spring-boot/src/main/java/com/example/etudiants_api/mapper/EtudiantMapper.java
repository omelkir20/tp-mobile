package com.example.etudiants_api.mapper;

import com.example.etudiants_api.dto.EtudiantDTO;
import com.example.etudiants_api.entity.Etudiant;
import com.example.etudiants_api.entity.Departement;

public class EtudiantMapper {

    public static EtudiantDTO toDTO(Etudiant e) {
        return EtudiantDTO.builder()
                .id(e.getId())
                .cin(e.getCin())
                .nom(e.getNom())
                .email(e.getEmail())
                .anneePremiereInscription(e.getAnneePremiereInscription())
                .departementId(e.getDepartement().getId())
                .departementNom(e.getDepartement().getNom())
                .build();
    }

    public static Etudiant toEntity(EtudiantDTO dto, Departement d) {
        return new Etudiant(
                dto.getId(),
                dto.getCin(),
                dto.getNom(),
                null, // dateNaissance (تنجم تزيدها)
                dto.getEmail(),
                dto.getAnneePremiereInscription(),
                d
        );
    }
}