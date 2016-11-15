/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Ejbs;

import com.itesm.Models.Infractor;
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
public class InfractorFacade extends AbstractFacade<Infractor> implements InfractorFacadeLocal {

    @PersistenceContext(unitName = "WebCopPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public InfractorFacade() {
        super(Infractor.class);
    }

    @Override
    public Infractor findByRfc(String rfc) {
        Query q = em.createQuery("SELECT i FROM Infractor i WHERE i.rfc = :r", Infractor.class);
        q.setParameter("r", rfc);
        return (Infractor) q.getSingleResult();
    }
    
}
