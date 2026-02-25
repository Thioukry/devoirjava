package com.example.panierclient.Models;
import lombok.Data;
import javax.persistence.*;
import java.util.List;
@Data
@Entity
public class LignePanier {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private int idPanier;
        private int quantite;
        private int idProduit;
        @OneToMany(mappedBy = "lignepanier", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
        private List<Panier> paniers;
        private List<Produit> produits;
    }


