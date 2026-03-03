package com.groupeisi.m2gl.mscommandes.repository;

import com.groupeisi.m2gl.mscommandes.entity.CommandeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<CommandeEntity, Long> {
    List<CommandeEntity> findByRefProduits(String refProduits);
}
