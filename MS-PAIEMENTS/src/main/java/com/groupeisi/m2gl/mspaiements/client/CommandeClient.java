package com.groupeisi.m2gl.mspaiements.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MS-COMMANDES", url = "${ms.commandes.url}")
public interface CommandeClient {
    
    @GetMapping("/api/commandes/{id}")
    ResponseEntity<Object> getCommandeById(@PathVariable Long id);
}
