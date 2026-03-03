package com.groupeisi.m2gl.mscommandes.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "commandes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;
    
    @Column(name = "prix", nullable = false)
    private int prix;
    
    @Column(name = "ref_produits", nullable = false, length = 50)
    private String refProduits;
    
    @Column(name = "quantite", nullable = false)
    private double quantite;
    
    public CommandeEntity(Date date, int prix, String refProduits, double quantite) {
        this.date = date != null ? date : new Date();
        this.prix = prix;
        this.refProduits = refProduits;
        this.quantite = quantite;
    }
}
