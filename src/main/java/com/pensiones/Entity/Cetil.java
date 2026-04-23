package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cetil")
public class Cetil implements Serializable {

	
private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_cetil")
	private Long id_Cetil;
	
	@Column(name = "numero_cetil")
	private String Numero_cetil;
	
	@Column(name = "fecha_cetil")
	private Date Fecha_cetil;
	
	@Column(name = "fecha_radicado")
	private Date Fecha_radicado;
	
	@Column(name = "observacion")
	private String Observacion;
	
	@Column(name = "fecha_creacion")
	private Date Fecha_creacion;
	
	@Column(name = "fecha_actualizacion")
	private Date Fecha_actualizacion;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;
	
	@JoinColumn(name ="id_empresa_fk",referencedColumnName ="id_Empresa")
	@ManyToOne(fetch = FetchType.LAZY)
	private Empresa empresa;
	
	@JoinColumn(name ="id_verificacion_fk",referencedColumnName ="id_Verificacion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Verificacion verificacion;
	
	@JoinColumn(name ="id_quyne_fk",referencedColumnName ="id_Quyne")
	@ManyToOne(fetch = FetchType.LAZY)
	private Quyne quyne;
	
	@OneToMany(mappedBy = "cetil", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<RangoCetil> rangosFecha = new ArrayList<>();

	public Long getId_Cetil() {
		return id_Cetil;
	}

	public void setId_Cetil(Long id_Cetil) {
		this.id_Cetil = id_Cetil;
	}

	public String getNumero_cetil() {
		return Numero_cetil;
	}

	public void setNumero_cetil(String numero_cetil) {
		Numero_cetil = numero_cetil;
	}

	public Date getFecha_cetil() {
		return Fecha_cetil;
	}

	public void setFecha_cetil(Date fecha_cetil) {
		Fecha_cetil = fecha_cetil;
	}

	public String getObservacion() {
		return Observacion;
	}

	public void setObservacion(String observacion) {
		Observacion = observacion;
	}

	public Date getFecha_creacion() {
		return Fecha_creacion;
	}

	public void setFecha_creacion(Date fecha_creacion) {
		Fecha_creacion = fecha_creacion;
	}

	public Date getFecha_actualizacion() {
		return Fecha_actualizacion;
	}

	public void setFecha_actualizacion(Date fecha_actualizacion) {
		Fecha_actualizacion = fecha_actualizacion;
	}

	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}

	public Empresa getEmpresa() {
		return empresa;
	}

	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}

	public List<RangoCetil> getRangosFecha() {
		return rangosFecha;
	}

	public void setRangosFecha(List<RangoCetil> rangosFecha) {
		this.rangosFecha = rangosFecha;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Verificacion getVerificacion() {
		return verificacion;
	}

	public void setVerificacion(Verificacion verificacion) {
		this.verificacion = verificacion;
	}

	public Date getFecha_radicado() {
		return Fecha_radicado;
	}

	public void setFecha_radicado(Date fecha_radicado) {
		Fecha_radicado = fecha_radicado;
	}

	public Quyne getQuyne() {
		return quyne;
	}

	public void setQuyne(Quyne quyne) {
		this.quyne = quyne;
	}

	
	
	
}
