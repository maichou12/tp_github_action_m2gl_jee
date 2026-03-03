package com.groupeisi.m2gl.msproduits.mapping;

import com.groupeisi.m2gl.msproduits.dto.ProduitDTO;
import com.groupeisi.m2gl.msproduits.entity.ProduitEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProduitMapper {
    ProduitDTO toProduitDTO(ProduitEntity produitEntity);
    ProduitEntity fromProduitDTO(ProduitDTO produitDTO);
    List<ProduitDTO> toProduitDTOList(List<ProduitEntity> produitEntities);
    List<ProduitEntity> fromProduitDTOList(List<ProduitDTO> produits);
}
