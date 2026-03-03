package com.groupeisi.m2gl.mscommandes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commande {
    
    private Long id;
    
    private Date date;
    
    @NotNull(message = "Le prix ne doit pas être null")
    @Positive(message = "Le prix doit être positif")
    private Integer prix;
    
    @NotBlank(message = "La référence produit ne doit pas être vide")
    @NotNull(message = "La référence produit ne doit pas être null")
    private String refProduits;
    
    @NotNull(message = "La quantité ne doit pas être null")
    @PositiveOrZero(message = "La quantité doit être positive ou zéro")
    private Double quantite;
}
