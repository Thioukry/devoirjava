package com.example.panierclient.Service;


import com.example.panierclient.Dao.PanierDao;
import com.example.panierclient.Models.Panier;

import com.example.panierclient.Config.FactoryJPA;

import javax.persistence.EntityManager;

    public class AjouterPanier {
        private final PanierDao dao;
        public AjouterPanier(PanierDao dao) {this.dao = dao;}
        public void ajout(Panier pan){
            EntityManager em = FactoryJPA.getManager();
            em.getTransaction().begin();
            dao.AjoutPanier(pan,em);
            em.getTransaction().commit();
        }
    }

