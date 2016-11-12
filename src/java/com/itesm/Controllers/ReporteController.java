/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Controllers;

import com.itesm.Ejbs.ReporteFacadeLocal;
import com.itesm.Models.Reporte;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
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

    @PostConstruct
    public void init() {
        this.reporte = new Reporte();
        this.reportes = new ArrayList<Reporte>();
    }
    
    public void listar(){
        this.reportes=this.reporteEJB.findAll();
    }
    
    public void crear(){
        this.reporteEJB.create(reporte);
        /*
        *Redirect to reporte view
        */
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
    
    public void redirectToCreatePage() throws IOException{
        String contextPath = FacesContext.getCurrentInstance().getExternalContext().getApplicationContextPath();
        FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/faces/views/reporte/Create.xhtml");
    }
    

    
}
