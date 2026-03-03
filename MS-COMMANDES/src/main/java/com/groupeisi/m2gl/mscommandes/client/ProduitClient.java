package com.groupeisi.m2gl.mscommandes.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MS-PRODUITS", url = "${ms.produits.url}")
public interface ProduitClient {
    
    @GetMapping("/api/produits/{ref}/exists")
    ResponseEntity<Boolean> checkProduitExists(@PathVariable String ref);
    
    @GetMapping("/api/produits/{ref}")
    ResponseEntity<Object> getProduitByRef(@PathVariable String ref);
}
