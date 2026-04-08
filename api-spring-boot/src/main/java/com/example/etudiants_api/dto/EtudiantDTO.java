package com.example.etudiants_api.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EtudiantDTO {

    private Long id;
    private String cin;
    private String nom;
    private String email;
    private int anneePremiereInscription;

    private Long departementId;
    private String departementNom;
}