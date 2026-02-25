package com.example.panierclient.Models;
import lombok.Data;
import javax.persistence.*;
import java.util.List;
@Data
@Entity
public class Produit {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String libelle;
        private double quantite;
        private int prix;
        private int dateProduit;
        @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
        private List<Panier> paniers;
        private List<LignePanier> lignePaniers;
    }

