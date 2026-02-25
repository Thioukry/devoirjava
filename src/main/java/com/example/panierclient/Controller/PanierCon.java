package com.example.panierclient.Controller;


import com.example.panierclient.Dao.PanierDao;
import com.example.panierclient.Models.Panier;
import com.example.panierclient.Service.AjouterPanier;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

    public class PanierCon {
        @FXML
        private TextField libT;
        private final AjouterPanier ajouterPanier = new AjouterPanier(new PanierDao());


        @FXML
        protected void addCategorie(){
            Panier pan= new Panier();
            pan.setNomComplet(libT.getText());
            ajouterPanier.ajout(pan);
        }
}
