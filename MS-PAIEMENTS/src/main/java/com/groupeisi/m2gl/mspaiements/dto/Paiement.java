package com.groupeisi.m2gl.mspaiements.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paiement {
    
    private Long id;
    
    @NotNull(message = "Le montant ne doit pas être null")
    @Positive(message = "Le montant doit être positif")
    private Double montant;
    
    private Date date;
    
    @NotNull(message = "L'ID de la commande ne doit pas être null")
    private Long idCommande;
}
