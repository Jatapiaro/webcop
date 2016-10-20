/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.itesm.Models;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacobotapia
 */
@Entity
@Table(name = "Reporte")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Reporte.findAll", query = "SELECT r FROM Reporte r"),
    @NamedQuery(name = "Reporte.findByIdReporte", query = "SELECT r FROM Reporte r WHERE r.idReporte = :idReporte"),
    @NamedQuery(name = "Reporte.findByFechaHora", query = "SELECT r FROM Reporte r WHERE r.fechaHora = :fechaHora")})
public class Reporte implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "idReporte")
    private Integer idReporte;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "titulo")
    private String titulo;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "hecho")
    private String hecho;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "folio")
    private String folio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fechaHora")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHora;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 65535)
    @Column(name = "calle")
    private String calle;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "reporteID")
    private Collection<Foto> fotoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "reporteID")
    private Collection<InfractorReporte> infractorReporteCollection;
    @JoinColumn(name = "sectorID", referencedColumnName = "idSector")
    @ManyToOne(optional = false)
    private Sector sectorID;
    @JoinColumn(name = "direccionID", referencedColumnName = "codigoPostal")
    @ManyToOne(optional = false)
    private Direccion direccionID;
    @JoinColumn(name = "denuncianteID", referencedColumnName = "idDenunciante")
    @ManyToOne(optional = false)
    private Denunciante denuncianteID;
    @JoinColumn(name = "camaraID", referencedColumnName = "idCamara")
    @ManyToOne(optional = false)
    private Camara camaraID;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "reporteID")
    private Collection<ElementoReporte> elementoReporteCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "reporteID")
    private Collection<Testigo> testigoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "reporteID")
    private Collection<Video> videoCollection;

    public Reporte() {
    }

    public Reporte(Integer idReporte) {
        this.idReporte = idReporte;
    }

    public Reporte(Integer idReporte, String titulo, String hecho, String folio, Date fechaHora, String calle) {
        this.idReporte = idReporte;
        this.titulo = titulo;
        this.hecho = hecho;
        this.folio = folio;
        this.fechaHora = fechaHora;
        this.calle = calle;
    }

    public Integer getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(Integer idReporte) {
        this.idReporte = idReporte;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getHecho() {
        return hecho;
    }

    public void setHecho(String hecho) {
        this.hecho = hecho;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    @XmlTransient
    public Collection<Foto> getFotoCollection() {
        return fotoCollection;
    }

    public void setFotoCollection(Collection<Foto> fotoCollection) {
        this.fotoCollection = fotoCollection;
    }

    @XmlTransient
    public Collection<InfractorReporte> getInfractorReporteCollection() {
        return infractorReporteCollection;
    }

    public void setInfractorReporteCollection(Collection<InfractorReporte> infractorReporteCollection) {
        this.infractorReporteCollection = infractorReporteCollection;
    }

    public Sector getSectorID() {
        return sectorID;
    }

    public void setSectorID(Sector sectorID) {
        this.sectorID = sectorID;
    }

    public Direccion getDireccionID() {
        return direccionID;
    }

    public void setDireccionID(Direccion direccionID) {
        this.direccionID = direccionID;
    }

    public Denunciante getDenuncianteID() {
        return denuncianteID;
    }

    public void setDenuncianteID(Denunciante denuncianteID) {
        this.denuncianteID = denuncianteID;
    }

    public Camara getCamaraID() {
        return camaraID;
    }

    public void setCamaraID(Camara camaraID) {
        this.camaraID = camaraID;
    }

    @XmlTransient
    public Collection<ElementoReporte> getElementoReporteCollection() {
        return elementoReporteCollection;
    }

    public void setElementoReporteCollection(Collection<ElementoReporte> elementoReporteCollection) {
        this.elementoReporteCollection = elementoReporteCollection;
    }

    @XmlTransient
    public Collection<Testigo> getTestigoCollection() {
        return testigoCollection;
    }

    public void setTestigoCollection(Collection<Testigo> testigoCollection) {
        this.testigoCollection = testigoCollection;
    }

    @XmlTransient
    public Collection<Video> getVideoCollection() {
        return videoCollection;
    }

    public void setVideoCollection(Collection<Video> videoCollection) {
        this.videoCollection = videoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReporte != null ? idReporte.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Reporte)) {
            return false;
        }
        Reporte other = (Reporte) object;
        if ((this.idReporte == null && other.idReporte != null) || (this.idReporte != null && !this.idReporte.equals(other.idReporte))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.itesm.Models.Reporte[ idReporte=" + idReporte + " ]";
    }
    
}
