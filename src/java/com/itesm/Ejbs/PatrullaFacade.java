/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Ejbs;

import com.itesm.Models.Elemento;
import com.itesm.Models.Patrulla;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 *
 * @author jacobotapia
 */
@Stateless
public class PatrullaFacade extends AbstractFacade<Patrulla> implements PatrullaFacadeLocal {

    @PersistenceContext(unitName = "WebCopPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PatrullaFacade() {
        super(Patrulla.class);
    }

    @Override
    public Patrulla findByPlacas(String placas) {
        Query q = em.createQuery("SELECT p FROM Patrulla p WHERE p.placas = :p AND p.activo = :a", Patrulla.class);
        q.setParameter("a", true);
        q.setParameter("p", placas);
        return (Patrulla) q.getSingleResult();
    }
    
}
