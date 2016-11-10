/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Controllers;

import com.itesm.Ejbs.ElementoFacadeLocal;
import com.itesm.Models.Elemento;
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
public class ElementoController implements Serializable{
    
    @EJB
    private ElementoFacadeLocal elementoEJB;
    private Elemento elemento;
    private List<Elemento> elementos;
    
    @PostConstruct
    public void init(){
        elemento=new Elemento();
        elementos=new ArrayList<Elemento>();
    }
    
    public void listar() throws Exception{
        this.elementos=this.elementoEJB.findAll();
        for(Elemento e : elementos){
            e.decrypt();
        }
    }
    
    public void crear() throws Exception{
        this.elemento.setActivo(true);
        this.elemento.encrypt();
        this.elementoEJB.create(elemento);
        this.elemento=null;
        this.elemento=new Elemento();
    }

    /**
     * @return the elemento
     */
    public Elemento getElemento() {
        return elemento;
    }

    /**
     * @param elemento the elemento to set
     */
    public void setElemento(Elemento elemento) {
        this.elemento = elemento;
    }

    /**
     * @return the elementos
     */
    public List<Elemento> getElementos() {
        return elementos;
    }

    /**
     * @param elementos the elementos to set
     */
    public void setElementos(List<Elemento> elementos) {
        this.elementos = elementos;
    }
    
}
