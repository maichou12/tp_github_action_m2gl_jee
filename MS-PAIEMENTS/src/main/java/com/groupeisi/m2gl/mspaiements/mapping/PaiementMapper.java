package com.groupeisi.m2gl.mspaiements.mapping;

import com.groupeisi.m2gl.mspaiements.dto.Paiement;
import com.groupeisi.m2gl.mspaiements.entity.PaiementEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {
    Paiement toPaiement(PaiementEntity paiementEntity);
    PaiementEntity fromPaiement(Paiement paiement);
    List<Paiement> toPaiementList(List<PaiementEntity> paiementEntities);
    List<PaiementEntity> fromPaiementList(List<Paiement> paiements);
}
