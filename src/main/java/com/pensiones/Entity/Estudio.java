package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudio")
public class Estudio implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_estudio")
	private Long id_Estudio;
	
	@Column(name = "checklistdocumentos")
	private String Checklistdocumentos;
	
	@Column(name = "causal")
	private String Causal;
	
	@Column(name = "cumpledocumentos")
	private boolean Cumpledocumentos;
	
	@Column(name = "liquidacion")
	private boolean Liquidacion;
	
	@Column(name = "reliquidacion")
	private boolean Reliquidacion;
	
	@Column(name = "observacion")
	private String Observacion;
	
	@Column(name = "fecha_actualizacion")
	private Date Fecha_actualizacion;
	
	@Column(name = "fecha_envio")
	private Date Fecha_envio;
	
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;


	public Long getId_Estudio() {
		return id_Estudio;
	}


	public void setId_Estudio(Long id_Estudio) {
		this.id_Estudio = id_Estudio;
	}


	public String getChecklistdocumentos() {
		return Checklistdocumentos;
	}


	public void setChecklistdocumentos(String checklistdocumentos) {
		Checklistdocumentos = checklistdocumentos;
	}


	public String getCausal() {
		return Causal;
	}


	public void setCausal(String causal) {
		Causal = causal;
	}


	public boolean isCumpledocumentos() {
		return Cumpledocumentos;
	}


	public void setCumpledocumentos(boolean cumpledocumentos) {
		Cumpledocumentos = cumpledocumentos;
	}


	public boolean isLiquidacion() {
		return Liquidacion;
	}


	public void setLiquidacion(boolean liquidacion) {
		Liquidacion = liquidacion;
	}


	public boolean isReliquidacion() {
		return Reliquidacion;
	}


	public void setReliquidacion(boolean reliquidacion) {
		Reliquidacion = reliquidacion;
	}


	public Solicitud getSolicitud() {
		return solicitud;
	}


	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	public String getObservacion() {
		return Observacion;
	}


	public void setObservacion(String observacion) {
		Observacion = observacion;
	}


	public Date getFecha_actualizacion() {
		return Fecha_actualizacion;
	}


	public void setFecha_actualizacion(Date fecha_actualizacion) {
		Fecha_actualizacion = fecha_actualizacion;
	}


	public Date getFecha_envio() {
		return Fecha_envio;
	}


	public void setFecha_envio(Date fecha_envio) {
		Fecha_envio = fecha_envio;
	}
	
	
	
}
