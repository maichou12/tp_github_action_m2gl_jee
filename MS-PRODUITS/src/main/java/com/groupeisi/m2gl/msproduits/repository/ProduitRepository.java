package com.groupeisi.m2gl.msproduits.repository;

import com.groupeisi.m2gl.msproduits.entity.ProduitEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProduitRepository extends JpaRepository<ProduitEntity, String> {
    Optional<ProduitEntity> findByRef(String ref);
}
