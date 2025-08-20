package com.pagam.service;

import com.pagam.entity.*;
import com.pagam.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MarketplaceService {

    private final ProduitRepository produitRepo;
    private final CommandeRepository commandeRepo;
    private final UtilisateurRepository userRepo;

    public Produit ajouterProduit(Produit produit, Long producteurId) {
        Utilisateur prod = userRepo.findById(producteurId).orElseThrow();
        produit.setProducteur(prod);
        return produitRepo.save(produit);
    }

    public List<Produit> listerProduits() {
        return produitRepo.findAll();
    }

    public Commande passerCommande(Long acheteurId, Long produitId, int quantite) {
        Utilisateur acheteur = userRepo.findById(acheteurId).orElseThrow();
        Produit produit = produitRepo.findById(produitId).orElseThrow();

        if (quantite > produit.getQuantite()) {
            throw new IllegalArgumentException("Quantité insuffisante en stock");
        }

        produit.setQuantite(produit.getQuantite() - quantite);
        produitRepo.save(produit);

        Commande cmd = Commande.builder()
                .acheteur(acheteur)
                .produit(produit)
                .quantite(quantite)
                .prixTotal(produit.getPrix() * quantite)
                .dateCommande(LocalDateTime.now())
                .statut("PENDING")
                .build();

        return commandeRepo.save(cmd);
    }

    public List<Commande> listerCommandesAcheteur(Long acheteurId) {
        return commandeRepo.findByAcheteurId(acheteurId);
    }
}
