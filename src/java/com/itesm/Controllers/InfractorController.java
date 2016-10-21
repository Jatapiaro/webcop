/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Controllers;

import com.itesm.Ejbs.InfractorFacadeLocal;
import com.itesm.Models.Infractor;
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
public class InfractorController implements Serializable{
    
    @EJB
    private InfractorFacadeLocal infractorEJB;
    private Infractor infractor;
    private List<Infractor> infractores;
    
    @PostConstruct
    public void init(){
        infractor=new Infractor();
        infractores=new ArrayList<Infractor>();
    }
    
    public void registrar() throws Exception{
        this.infractor.encrypt();
        this.infractorEJB.create(infractor);
    }
    
    public void listar() throws Exception{
        this.infractores=this.infractorEJB.findAll();
        for(Infractor f:infractores){
            f.decrypt();
        }
    }
    

    /**
     * @return the infractor
     */
    public Infractor getInfractor() {
        return infractor;
    }

    /**
     * @param infractor the infractor to set
     */
    public void setInfractor(Infractor infractor) {
        this.infractor = infractor;
    }

    /**
     * @return the infractores
     */
    public List<Infractor> getInfractores() {
        return infractores;
    }

    /**
     * @param infractores the infractores to set
     */
    public void setInfractores(List<Infractor> infractores) {
        this.infractores = infractores;
    }
    
}
