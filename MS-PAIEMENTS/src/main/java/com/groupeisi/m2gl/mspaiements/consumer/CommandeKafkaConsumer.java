package com.groupeisi.m2gl.mspaiements.consumer;

import com.groupeisi.m2gl.mspaiements.dto.Paiement;
import com.groupeisi.m2gl.mspaiements.service.PaiementService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CommandeKafkaConsumer {
    
    private static final Logger logger = LoggerFactory.getLogger(CommandeKafkaConsumer.class);
    
    private final PaiementService paiementService;
    
    @KafkaListener(topics = "paiement-commande", groupId = "paiement-group")
    public void consumeCommandeEvent(Object commandeData) {
        logger.info("Message reçu du topic paiement-commande: {}", commandeData);
        
        try {
            // Convertir les données reçues en Map pour extraire les informations
            if (commandeData instanceof Map) {
                Map<String, Object> commandeMap = (Map<String, Object>) commandeData;
                
                Long idCommande = null;
                Double montant = null;
                
                // Extraire l'ID de la commande
                if (commandeMap.get("id") instanceof Number) {
                    idCommande = ((Number) commandeMap.get("id")).longValue();
                }
                
                // Extraire le prix comme montant
                if (commandeMap.get("prix") instanceof Number) {
                    montant = ((Number) commandeMap.get("prix")).doubleValue();
                }
                
                if (idCommande != null && montant != null) {
                    // Créer automatiquement un paiement
                    Paiement paiement = new Paiement();
                    paiement.setIdCommande(idCommande);
                    paiement.setMontant(montant);
                    paiement.setDate(new Date());
                    
                    paiementService.createPaiement(paiement);
                    logger.info("Paiement créé automatiquement pour la commande ID: {}", idCommande);
                } else {
                    logger.warn("Impossible d'extraire les informations nécessaires de la commande");
                }
            } else {
                logger.warn("Format de données non reconnu: {}", commandeData.getClass());
            }
        } catch (Exception e) {
            logger.error("Erreur lors du traitement du message Kafka: {}", e.getMessage(), e);
        }
    }
}
