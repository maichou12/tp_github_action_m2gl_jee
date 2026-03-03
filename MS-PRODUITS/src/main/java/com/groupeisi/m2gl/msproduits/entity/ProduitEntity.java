package com.groupeisi.m2gl.msproduits.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "produits")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProduitEntity {
    
    @Id
    @Column(name = "ref", length = 50)
    private String ref;
    
    @Column(name = "nom", nullable = false, length = 100)
    private String nom;
    
    @Column(name = "stock", nullable = false)
    private double stock;
}
