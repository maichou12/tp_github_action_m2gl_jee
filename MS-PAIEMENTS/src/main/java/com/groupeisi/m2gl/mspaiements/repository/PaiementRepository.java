package com.groupeisi.m2gl.mspaiements.repository;

import com.groupeisi.m2gl.mspaiements.entity.PaiementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<PaiementEntity, Long> {
    List<PaiementEntity> findByIdCommande(Long idCommande);
}
