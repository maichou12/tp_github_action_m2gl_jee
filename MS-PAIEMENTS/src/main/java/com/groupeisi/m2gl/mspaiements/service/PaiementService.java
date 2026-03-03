package com.groupeisi.m2gl.mspaiements.service;

import com.groupeisi.m2gl.mspaiements.client.CommandeClient;
import com.groupeisi.m2gl.mspaiements.dto.Paiement;
import com.groupeisi.m2gl.mspaiements.entity.PaiementEntity;
import com.groupeisi.m2gl.mspaiements.exception.EntityNotFoundException;
import com.groupeisi.m2gl.mspaiements.exception.RequestException;
import com.groupeisi.m2gl.mspaiements.mapping.PaiementMapper;
import com.groupeisi.m2gl.mspaiements.repository.PaiementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaiementService {
    
    private final PaiementRepository paiementRepository;
    private final CommandeClient commandeClient;
    private final PaiementMapper paiementMapper;
    
    public List<Paiement> getAllPaiements() {
        return paiementRepository.findAll().stream()
                .map(paiementMapper::toPaiement)
                .collect(Collectors.toList());
    }
    
    public Paiement getPaiementById(Long id) {
        PaiementEntity paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paiement avec l'ID " + id + " n'existe pas"));
        return paiementMapper.toPaiement(paiement);
    }
    
    @Transactional
    public Paiement createPaiement(Paiement paiement) {
        // Vérifier que la commande existe
        ResponseEntity<Object> commandeResponse = commandeClient.getCommandeById(paiement.getIdCommande());
        
        if (commandeResponse.getStatusCode().is2xxSuccessful() && commandeResponse.getBody() != null) {
            // Initialiser la date si null
            if (paiement.getDate() == null) {
                paiement.setDate(new Date());
            }
            
            // Convertir DTO en Entity
            PaiementEntity paiementEntity = paiementMapper.fromPaiement(paiement);
            
            // Sauvegarder le paiement
            PaiementEntity savedPaiement = paiementRepository.save(paiementEntity);
            return paiementMapper.toPaiement(savedPaiement);
        }
        
        throw new RequestException("La commande avec l'ID " + paiement.getIdCommande() + " n'existe pas", HttpStatus.BAD_REQUEST);
    }
    
    public Paiement updatePaiement(Long id, Paiement paiement) {
        PaiementEntity existingPaiement = paiementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paiement avec l'ID " + id + " n'existe pas"));
        
        paiement.setId(id);
        PaiementEntity paiementEntity = paiementMapper.fromPaiement(paiement);
        PaiementEntity updatedPaiement = paiementRepository.save(paiementEntity);
        return paiementMapper.toPaiement(updatedPaiement);
    }
    
    public void deletePaiement(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new EntityNotFoundException("Paiement avec l'ID " + id + " n'existe pas");
        }
        paiementRepository.deleteById(id);
    }
    
    public List<Paiement> getPaiementsByCommandeId(Long idCommande) {
        return paiementRepository.findByIdCommande(idCommande).stream()
                .map(paiementMapper::toPaiement)
                .collect(Collectors.toList());
    }
}
