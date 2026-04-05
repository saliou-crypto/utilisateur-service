package com.bibliotheque.utilisateurservice.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmpruntEventDTO {
    private Long empruntId;
    private Long livreId;
    private Long utilisateurId;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
}