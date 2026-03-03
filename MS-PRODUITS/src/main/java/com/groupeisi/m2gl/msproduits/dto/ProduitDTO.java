package com.groupeisi.m2gl.msproduits.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProduitDTO {
    private String ref;
    
    @NotBlank(message = "Le nom ne doit pas être vide")
    @NotNull(message = "Le nom ne doit pas être null")
    private String nom;
    
    @NotNull(message = "Le stock ne doit pas être null")
    @PositiveOrZero(message = "Le stock doit être positif ou zéro")
    private Double stock;
}
