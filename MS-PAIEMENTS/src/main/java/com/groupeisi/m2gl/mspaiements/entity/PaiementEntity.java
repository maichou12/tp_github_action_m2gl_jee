package com.groupeisi.m2gl.mspaiements.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "paiements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "montant", nullable = false)
    private double montant;
    
    @Column(name = "date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;
    
    @Column(name = "id_commande", nullable = false)
    private Long idCommande;
    
    public PaiementEntity(double montant, Date date, Long idCommande) {
        this.montant = montant;
        this.date = date != null ? date : new Date();
        this.idCommande = idCommande;
    }
}
