/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Controllers;

import com.itesm.Dao.Dao;
import com.itesm.Ejbs.DenuncianteFacadeLocal;
import com.itesm.Ejbs.DireccionFacadeLocal;
import com.itesm.Ejbs.ElementoFacadeLocal;
import com.itesm.Ejbs.ElementoReporteFacadeLocal;
import com.itesm.Ejbs.PatrullaFacadeLocal;
import com.itesm.Ejbs.ReporteFacadeLocal;
import com.itesm.Models.Direccion;
import com.itesm.Models.Elemento;
import com.itesm.Models.ElementoReporte;
import com.itesm.Models.Patrulla;
import com.itesm.Models.Reporte;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author jacobotapia
 */
@Named
@ViewScoped
public class ReporteController implements Serializable{
    
    @EJB
    private ReporteFacadeLocal reporteEJB;
    private Reporte reporte;
    private List<Reporte> reportes;
    private ElementoReporte elementoReporte;

    @EJB
    private DireccionFacadeLocal direccionEJB;
    
    @EJB
    private DenuncianteFacadeLocal denuncianteEJB;
    
    @EJB
    private ElementoFacadeLocal elementoEJB;
    
    @EJB
    private PatrullaFacadeLocal patrullaEJB;
    
    @EJB
    private ElementoReporteFacadeLocal elementoReporteEJB;
    
    @PostConstruct
    public void init() {
        this.reporte = new Reporte();
        this.reportes = new ArrayList<Reporte>();
        this.elementoReporte = new ElementoReporte();
    }
    
    public void listar() throws Exception{
        this.reportes=this.reporteEJB.findAll();
        for(Reporte r : reportes){
            r.decryptList();
        }
    }
    
    public void crear() throws Exception{
        this.reporte.encrypt();
        this.denuncianteEJB.create(this.reporte.getDenuncianteID());
        this.reporteEJB.create(reporte);
        this.redirectToViewPage(this.reporte.getIdReporte());
    }

    /**
     * @return the reporte
     */
    public Reporte getReporte() {
        return reporte;
    }

    /**
     * @param reporte the reporte to set
     */
    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }

    /**
     * @return the reportes
     */
    public List<Reporte> getReportes() {
        return reportes;
    }

    /**
     * @param reportes the reportes to set
     */
    public void setReportes(List<Reporte> reportes) {
        this.reportes = reportes;
    }
    
    public void validarDireccion() throws Exception {
        Direccion d = this.direccionEJB.find(this.reporte.getDireccionID().getCodigoPostal());
        d.decrypt();
        this.reporte.setDireccionID(d);
    }
    
    public void validarDireccion2() throws Exception {
        Direccion d = this.direccionEJB.find(this.reporte.getDenuncianteID().getDireccionID().getCodigoPostal());
        d.decrypt();
        this.reporte.getDenuncianteID().setDireccionID(d);
    }
    
    public Date currentMinDate() {
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = new Date();
        date.setHours(0);
        date.setMinutes(0);
        date.setSeconds(0);
        return date;
    }

    public Date currentMaxDate() {
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = new Date();
        date.setHours(23);
        date.setMinutes(59);
        date.setSeconds(59);
        return date;
    }
    
    public void loadReporte() throws Exception{
        try{
            ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
            Map<String, Object> sessionMap = externalContext.getSessionMap();
            Object id = sessionMap.get("id");
            this.reporte = this.reporteEJB.find(id);
            this.reporte.decrypt();
        }catch(Exception e){
            throw e;
        }
    }
    
    public void redirectToViewPage(Object id) throws IOException{
        ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
        Map<String, Object> sessionMap = externalContext.getSessionMap();
        sessionMap.put("id", id);
        String contextPath = FacesContext.getCurrentInstance().getExternalContext().getApplicationContextPath();
        FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/faces/views/reporte/View.xhtml");
    }
    
    public void redirectToCreatePage() throws IOException{
        String contextPath = FacesContext.getCurrentInstance().getExternalContext().getApplicationContextPath();
        FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/faces/views/reporte/Create.xhtml");
    }

    /**
     * @return the elementoReporte
     */
    public ElementoReporte getElementoReporte() {
        return elementoReporte;
    }

    /**
     * @param elementoReporte the elementoReporte to set
     */
    public void setElementoReporte(ElementoReporte elementoReporte) {
        this.elementoReporte = elementoReporte;
    }
    
    public void aniadirElementoReporte() throws Exception{
        this.reporte.encrypt();
        this.elementoReporte.setContesto(false);
        this.elementoReporte.setReporteID(this.reporte);
        this.reporte.getElementoReporteList().add(elementoReporte);
        this.elementoReporteEJB.create(elementoReporte);
        this.reporteEJB.edit(reporte);
        this.elementoReporte = null;
        this.elementoReporte = new ElementoReporte();
        //this.reporte.decrypt();
    }
    
    public void buscarElemento() throws Exception{
        String placa = this.elementoReporte.getElementoID().getPlaca();
        Elemento e = this.elementoEJB.findByPlaca(placa);
        e.decrypt();
        this.elementoReporte.setElementoID(e);
    }
    
    public void buscarPatrulla() throws Exception {
        String placas = this.elementoReporte.getPatrullaID().getPlacas();
        Dao d = new Dao();
        placas = d.encrypt(placas);
        Patrulla p = this.patrullaEJB.findByPlacas(placas);
        p.decrypt();
        this.elementoReporte.setPatrullaID(p);
    }
    
    public void buscarElementoReporte(int id){
        for(ElementoReporte e : this.reporte.getElementoReporteList()){
            if(e.getIdElementoReporte().intValue() == id){
                this.elementoReporte = e;
                break;
            }
        }
    }
    
    public void agregarParteInformativo() throws Exception{
        this.elementoReporte.setContesto(true);
        this.elementoReporte.encrypt();
        this.elementoReporteEJB.edit(elementoReporte);
        /*for (ElementoReporte e : this.reporte.getElementoReporteList()) {
            if (e.getIdElementoReporte().equals(elementoReporte.getElementoID())) {
                
            }
        }*/
        //this.elementoReporte.decrypt();
        this.elementoReporte = null;
        this.elementoReporte = new ElementoReporte();
    }
    
    
    

    
}
