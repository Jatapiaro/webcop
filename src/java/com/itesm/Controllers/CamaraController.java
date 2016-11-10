/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Controllers;

import com.itesm.Ejbs.CamaraFacadeLocal;
import com.itesm.Ejbs.DireccionFacadeLocal;
import com.itesm.Models.Camara;
import com.itesm.Models.Direccion;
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
public class CamaraController implements Serializable{

    @EJB
    CamaraFacadeLocal camaraEJB;
    private Camara camara;
    private List<Camara> camaras;
    
    @EJB
    DireccionFacadeLocal direccionEJB;
    
    @PostConstruct
    public void init(){
        this.camara=new Camara();
        this.camaras=new ArrayList<Camara>();
    }
    
    public void listar(){
        this.camaras=this.camaraEJB.findAll();
    }
    
    public void crear(){
        this.camaraEJB.create(camara);
    }

    /**
     * @return the camara
     */
    public Camara getCamara() {
        return camara;
    }

    /**
     * @param camara the camara to set
     */
    public void setCamara(Camara camara) {
        this.camara = camara;
    }

    /**
     * @return the camaras
     */
    public List<Camara> getCamaras() {
        return camaras;
    }

    /**
     * @param camaras the camaras to set
     */
    public void setCamaras(List<Camara> camaras) {
        this.camaras = camaras;
    }
    
    public void validarDireccion() throws Exception{
        Direccion d=this.direccionEJB.find(this.camara.getIdDireccion().getCodigoPostal());
        System.out.println("Direccion: "+d);
        if(d!=null){
            d.decrypt();
            this.camara.setIdDireccion(d);
        }else{
            d=new Direccion();
            d.setColonia(null);
            this.camara.setIdDireccion(d);
        }
    }
    
    
}
