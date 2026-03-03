package com.groupeisi.m2gl.mscommandes.service;

import com.groupeisi.m2gl.mscommandes.client.ProduitClient;
import com.groupeisi.m2gl.mscommandes.dto.Commande;
import com.groupeisi.m2gl.mscommandes.entity.CommandeEntity;
import com.groupeisi.m2gl.mscommandes.exception.EntityNotFoundException;
import com.groupeisi.m2gl.mscommandes.exception.RequestException;
import com.groupeisi.m2gl.mscommandes.mapping.CommandeMapper;
import com.groupeisi.m2gl.mscommandes.repository.CommandeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommandeService {
    
    private final CommandeRepository commandeRepository;
    private final ProduitClient produitClient;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final CommandeMapper commandeMapper;
    
    private static final String KAFKA_TOPIC = "paiement-commande";
    
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll().stream()
                .map(commandeMapper::toCommande)
                .collect(Collectors.toList());
    }
    
    public Commande getCommandeById(Long id) {
        CommandeEntity commande = commandeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Commande avec l'ID " + id + " n'existe pas"));
        return commandeMapper.toCommande(commande);
    }
    
    @Transactional
    public Commande createCommande(Commande commande) {
        // Vérifier que le produit existe
        ResponseEntity<Boolean> produitExists = produitClient.checkProduitExists(commande.getRefProduits());
        
        if (produitExists.getBody() == null || !produitExists.getBody()) {
            throw new RequestException("Le produit avec la référence " + commande.getRefProduits() + " n'existe pas", HttpStatus.BAD_REQUEST);
        }
        
        // Initialiser la date si null
        if (commande.getDate() == null) {
            commande.setDate(new Date());
        }
        
        // Convertir DTO en Entity
        CommandeEntity commandeEntity = commandeMapper.fromCommande(commande);
        
        // Sauvegarder la commande
        CommandeEntity savedCommande = commandeRepository.save(commandeEntity);
        
        // Publier l'événement Kafka
        kafkaTemplate.send(KAFKA_TOPIC, savedCommande);
        
        return commandeMapper.toCommande(savedCommande);
    }
    
    public Commande updateCommande(Long id, Commande commande) {
        CommandeEntity existingCommande = commandeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Commande avec l'ID " + id + " n'existe pas"));
        
        commande.setId(id);
        CommandeEntity commandeEntity = commandeMapper.fromCommande(commande);
        CommandeEntity updatedCommande = commandeRepository.save(commandeEntity);
        return commandeMapper.toCommande(updatedCommande);
    }
    
    public void deleteCommande(Long id) {
        if (!commandeRepository.existsById(id)) {
            throw new EntityNotFoundException("Commande avec l'ID " + id + " n'existe pas");
        }
        commandeRepository.deleteById(id);
    }
    
    public List<Commande> getCommandesByRefProduit(String refProduit) {
        return commandeRepository.findByRefProduits(refProduit).stream()
                .map(commandeMapper::toCommande)
                .collect(Collectors.toList());
    }
}
