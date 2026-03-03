package com.groupeisi.m2gl.msproduits.service;

import com.groupeisi.m2gl.msproduits.dto.ProduitDTO;
import com.groupeisi.m2gl.msproduits.entity.ProduitEntity;
import com.groupeisi.m2gl.msproduits.exception.EntityNotFoundException;
import com.groupeisi.m2gl.msproduits.exception.RequestException;
import com.groupeisi.m2gl.msproduits.mapping.ProduitMapper;
import com.groupeisi.m2gl.msproduits.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProduitService {
    
    private final ProduitRepository produitRepository;
    private final ProduitMapper produitMapper;
    
    public List<ProduitDTO> getAllProduits() {
        return produitRepository.findAll().stream()
                .map(produitMapper::toProduitDTO)
                .collect(Collectors.toList());
    }
    
    @Cacheable(value = "produits", key = "#ref")
    public ProduitDTO getProduitByRef(String ref) {
        ProduitEntity produit = produitRepository.findByRef(ref)
                .orElseThrow(() -> new EntityNotFoundException("Produit avec la référence " + ref + " n'existe pas"));
        return produitMapper.toProduitDTO(produit);
    }
    
    public ProduitDTO createProduit(ProduitDTO produitDTO) {
        if (produitRepository.existsById(produitDTO.getRef())) {
            throw new RequestException("Un produit avec la référence " + produitDTO.getRef() + " existe déjà", HttpStatus.CONFLICT);
        }
        ProduitEntity produit = produitMapper.fromProduitDTO(produitDTO);
        ProduitEntity savedProduit = produitRepository.save(produit);
        return produitMapper.toProduitDTO(savedProduit);
    }
    
    public ProduitDTO updateProduit(String ref, ProduitDTO produitDTO) {
        ProduitEntity existingProduit = produitRepository.findByRef(ref)
                .orElseThrow(() -> new EntityNotFoundException("Produit avec la référence " + ref + " n'existe pas"));
        
        produitDTO.setRef(ref);
        ProduitEntity produit = produitMapper.fromProduitDTO(produitDTO);
        ProduitEntity updatedProduit = produitRepository.save(produit);
        return produitMapper.toProduitDTO(updatedProduit);
    }
    
    public void deleteProduit(String ref) {
        if (!produitRepository.existsById(ref)) {
            throw new EntityNotFoundException("Produit avec la référence " + ref + " n'existe pas");
        }
        produitRepository.deleteById(ref);
    }
    
    public boolean existsByRef(String ref) {
        return produitRepository.existsById(ref);
    }
}
