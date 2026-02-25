package com.example.panierclient.Controller;

import com.example.panierclient.Models.LignePanier;
import com.example.panierclient.Models.Produit;

import java.util.List;

public class LignePanierCon {
    @RestController
    @RequestMapping("/api/panier")
    public class LignePanierController {

        @Autowired
        private LignePanierController lignePaniercon;

        @Autowired
        private ProduitRepository produitRepository;


        @PostMapping("/ajouter")
        public LignePanier ajouterAuPanier(@RequestParam Long produitId, @RequestParam int quantite) {
            Produit produit = produitRepository.findById(produitId)
                    .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

            LignePanier ligne = new LignePanier();
            ligne.setProduit(produit);
            ligne.setQuantite(quantite);

            return lignePanierRepository.save(ligne);
        }

        @GetMapping
        public List<LignePanier> getPanier() {
            return lignePanierRepository.findAll();
        }


        @PutMapping("/modifier/{id}")
        public LignePanier updateQuantite(@PathVariable Long id, @RequestParam int nouvelleQuantite) {
            LignePanier ligne = lignePanierRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Ligne panier non trouvée"));

            ligne.setQuantite(nouvelleQuantite);
            return lignePanierRepository.save(ligne);
        }


        @DeleteMapping("/supprimer/{id}")
        public void deleteLigne(@PathVariable Long id) {
            lignePanierRepository.deleteById(id);
        }
    }

}
