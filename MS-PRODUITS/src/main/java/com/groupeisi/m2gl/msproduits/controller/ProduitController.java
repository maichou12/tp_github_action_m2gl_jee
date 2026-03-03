package com.groupeisi.m2gl.msproduits.controller;

import com.groupeisi.m2gl.msproduits.dto.ProduitDTO;
import com.groupeisi.m2gl.msproduits.service.ProduitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {
    
    private final ProduitService produitService;
    
    @GetMapping
    public ResponseEntity<List<ProduitDTO>> getAllProduits() {
        List<ProduitDTO> produits = produitService.getAllProduits();
        return ResponseEntity.ok(produits);
    }
    
    @GetMapping("/{ref}")
    public ResponseEntity<ProduitDTO> getProduitByRef(@PathVariable String ref) {
        ProduitDTO produit = produitService.getProduitByRef(ref);
        return ResponseEntity.ok(produit);
    }
    
    @PostMapping
    public ResponseEntity<ProduitDTO> createProduit(@Valid @RequestBody ProduitDTO produitDTO) {
        ProduitDTO createdProduit = produitService.createProduit(produitDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduit);
    }
    
    @PutMapping("/{ref}")
    public ResponseEntity<ProduitDTO> updateProduit(@PathVariable String ref, @Valid @RequestBody ProduitDTO produitDTO) {
        ProduitDTO updatedProduit = produitService.updateProduit(ref, produitDTO);
        return ResponseEntity.ok(updatedProduit);
    }
    
    @DeleteMapping("/{ref}")
    public ResponseEntity<Void> deleteProduit(@PathVariable String ref) {
        produitService.deleteProduit(ref);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{ref}/exists")
    public ResponseEntity<Boolean> checkProduitExists(@PathVariable String ref) {
        boolean exists = produitService.existsByRef(ref);
        return ResponseEntity.ok(exists);
    }
}
