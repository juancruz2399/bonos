package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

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
@Table(name = "verificacion")
public class Verificacion implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_verificacion")
	private Long id_Verificacion;
	
	@Column(name = "nombre_verificacion")
	private String Nombre_verificacion;
	
	@Column(name = "cumple")
	private boolean Cumple;
	
	@Column(name = "visto")
	private boolean Visto;
	
	@Column(name = "checklist")
	private boolean Checklist;
	
	@Column(name = "observacion")
	private String Observacion;
	
	@Column(name = "confirmacion")
	private boolean Confirmacion;
	
	@Column(name = "objetado")
	private boolean Objetado;
	
	@Column(name = "numero_radicado")
	private String Numero_radicado;
	
	@Column(name = "fecha_radicacion")
	private Date Fecha_radicacion;
	
	@Column(name = "fecha_verificacion")
	private Date Fecha_verificacion;

	@Column(name = "fecha_inicio")
	private Date Fecha_inicio;
	
	@Column(name = "fecha_final")
	private Date Fecha_final;
	
	@Column(name = "fecha_ultima_actualizacion")
	private Date Fecha_ultima_actualizacion;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;

	

	public Long getId_Verificacion() {
		return id_Verificacion;
	}


	public void setId_Verificacion(Long id_Verificacion) {
		this.id_Verificacion = id_Verificacion;
	}


	public String getNombre_verificacion() {
		return Nombre_verificacion;
	}


	public void setNombre_verificacion(String nombre_verificacion) {
		Nombre_verificacion = nombre_verificacion;
	}


	public boolean isCumple() {
		return Cumple;
	}


	public void setCumple(boolean cumple) {
		Cumple = cumple;
	}


	public boolean isVisto() {
		return Visto;
	}


	public void setVisto(boolean visto) {
		Visto = visto;
	}


	public String getObservacion() {
		return Observacion;
	}


	public void setObservacion(String observacion) {
		Observacion = observacion;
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


	public Date getFecha_verificacion() {
		return Fecha_verificacion;
	}


	public void setFecha_verificacion(Date fecha_verificacion) {
		Fecha_verificacion = fecha_verificacion;
	}


	public Date getFecha_inicio() {
		return Fecha_inicio;
	}


	public void setFecha_inicio(Date fecha_inicio) {
		Fecha_inicio = fecha_inicio;
	}


	public Date getFecha_final() {
		return Fecha_final;
	}


	public void setFecha_final(Date fecha_final) {
		Fecha_final = fecha_final;
	}


	public Date getFecha_ultima_actualizacion() {
		return Fecha_ultima_actualizacion;
	}


	public void setFecha_ultima_actualizacion(Date fecha_ultima_actualizacion) {
		Fecha_ultima_actualizacion = fecha_ultima_actualizacion;
	}


	public String getNumero_radicado() {
		return Numero_radicado;
	}


	public void setNumero_radicado(String numero_radicado) {
		Numero_radicado = numero_radicado;
	}


	public Date getFecha_radicacion() {
		return Fecha_radicacion;
	}


	public void setFecha_radicacion(Date fecha_radicacion) {
		Fecha_radicacion = fecha_radicacion;
	}


	public boolean isChecklist() {
		return Checklist;
	}


	public void setChecklist(boolean checklist) {
		Checklist = checklist;
	}


	public boolean isConfirmacion() {
		return Confirmacion;
	}


	public void setConfirmacion(boolean confirmacion) {
		Confirmacion = confirmacion;
	}


	public boolean isObjetado() {
		return Objetado;
	}


	public void setObjetado(boolean objetado) {
		Objetado = objetado;
	}
	
	
}
