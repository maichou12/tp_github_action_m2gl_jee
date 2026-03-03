package com.groupeisi.m2gl.mscommandes.mapping;

import com.groupeisi.m2gl.mscommandes.dto.Commande;
import com.groupeisi.m2gl.mscommandes.entity.CommandeEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CommandeMapper {
    Commande toCommande(CommandeEntity commandeEntity);
    CommandeEntity fromCommande(Commande commande);
    List<Commande> toCommandeList(List<CommandeEntity> commandeEntities);
    List<CommandeEntity> fromCommandeList(List<Commande> commandes);
}
