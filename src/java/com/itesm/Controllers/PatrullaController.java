/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Controllers;

import com.itesm.Ejbs.PatrullaFacadeLocal;
import com.itesm.Models.Patrulla;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author jacobotapia
 */
@Named
@ViewScoped
public class PatrullaController implements Serializable{
    
    
    @EJB
    PatrullaFacadeLocal patrullaEJB;
    private Patrulla patrulla;
    private List<Patrulla> patrullas;
    
    @PostConstruct
    public void init(){
        this.patrulla = new Patrulla();
        this.patrullas = new ArrayList<Patrulla>();
    }
    
    public void listar() throws Exception{
        this.patrullas=this.patrullaEJB.findAll();
        for(Patrulla p : patrullas){
            p.decrypt();
        }
    }
    
    public void crear() throws Exception{
        this.patrulla.setActivo(true);
        this.patrulla.encrypt();
        this.patrullaEJB.create(patrulla);
        this.patrulla=null;
        this.patrulla=new Patrulla();
    }

    /**
     * @return the patrulla
     */
    public Patrulla getPatrulla() {
        return patrulla;
    }

    /**
     * @param patrulla the patrulla to set
     */
    public void setPatrulla(Patrulla patrulla) {
        this.patrulla = patrulla;
    }

    /**
     * @return the patrullas
     */
    public List<Patrulla> getPatrullas() {
        return patrullas;
    }

    /**
     * @param patrullas the patrullas to set
     */
    public void setPatrullas(List<Patrulla> patrullas) {
        this.patrullas = patrullas;
    }
    
    
}
