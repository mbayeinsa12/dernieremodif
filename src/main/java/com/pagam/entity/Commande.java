package com.pagam.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Utilisateur acheteur;

    @ManyToOne
    private Produit produit;

    private int quantite;

    private double prixTotal;

    private LocalDateTime dateCommande;

    private String statut;  // EX: PENDING, CONFIRMED, DELIVERED
}
