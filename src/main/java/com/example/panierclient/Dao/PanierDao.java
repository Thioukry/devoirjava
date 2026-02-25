package com.example.panierclient.Dao;

import com.example.panierclient.Models.Panier;

import javax.persistence.EntityManager;

public class PanierDao {
    public void AjoutPanier(Panier pan, EntityManager em) {
        em.persist(pan);
    }

}