package com.example.panierclient.Models;

import lombok.Data;

import javax.persistence.*;
import java.util.List;
    @Data
    @Entity
    public class Panier {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String nomComplet;
        private int datecreation;
        @OneToMany(mappedBy = "panier", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
        private List<Produit> produits;
        private List<LignePanier> lignePaniers;
    }

