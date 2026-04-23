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
@Table(name = "objecion")
public class Objecion implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_objecion")
	private Long id_Objecion;
	
	@Column(name = "fecha_objecion")
	private Date Fecha_objecion;
	
	@Column(name = "fecha_radicacion")
	private Date Fecha_radicacion;
	
	@Column(name = "fecha_respuesta")
	private Date Fecha_respuesta;
	
	@Column(name = "fecha_creacion")
	private Date Fecha_creacion;
	
	@Column(name = "fecha_actualizacion")
	private Date Fecha_actualizacion;
	
	@Column(name = "fecha_solucion")
	private Date Fecha_solucion;
	
	@Column(name = "solucion")
	private String Solucion;
	
	@Column(name = "estado")
	private int Estado;
	
	@Column(name = "terminado")
	private boolean Terminado;
	
	@Column(name = "observacion")
	private String Observacion;
	
	@Column(name = "numero_radicado")
	private String Numero_radicado;
	
	@Column(name = "numero_radicado_solucion")
	private String Numero_radicado_solucion;
	
	@JoinColumn(name ="id_verificacion_fk",referencedColumnName ="id_Verificacion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Verificacion verificacion;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;
	
	@JoinColumn(name ="id_actuacion_fk",referencedColumnName ="id_Actuacion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Actuacion actuacion;

	public Long getId_Objecion() {
		return id_Objecion;
	}

	public void setId_Objecion(Long id_Objecion) {
		this.id_Objecion = id_Objecion;
	}

	public Date getFecha_objecion() {
		return Fecha_objecion;
	}

	public void setFecha_objecion(Date fecha_objecion) {
		Fecha_objecion = fecha_objecion;
	}

	public Date getFecha_respuesta() {
		return Fecha_respuesta;
	}

	public void setFecha_respuesta(Date fecha_respuesta) {
		Fecha_respuesta = fecha_respuesta;
	}

	public int getEstado() {
		return Estado;
	}

	public void setEstado(int estado) {
		Estado = estado;
	}

	public String getObservacion() {
		return Observacion;
	}

	public void setObservacion(String observacion) {
		Observacion = observacion;
	}

	public Verificacion getVerificacion() {
		return verificacion;
	}

	public void setVerificacion(Verificacion verificacion) {
		this.verificacion = verificacion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Actuacion getActuacion() {
		return actuacion;
	}

	public void setActuacion(Actuacion actuacion) {
		this.actuacion = actuacion;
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

	public String getNumero_radicado() {
		return Numero_radicado;
	}

	public void setNumero_radicado(String numero_radicado) {
		Numero_radicado = numero_radicado;
	}

	public Date getFecha_solucion() {
		return Fecha_solucion;
	}

	public void setFecha_solucion(Date fecha_solucion) {
		Fecha_solucion = fecha_solucion;
	}

	public String getSolucion() {
		return Solucion;
	}

	public void setSolucion(String solucion) {
		Solucion = solucion;
	}

	public Date getFecha_radicacion() {
		return Fecha_radicacion;
	}

	public void setFecha_radicacion(Date fecha_radicacion) {
		Fecha_radicacion = fecha_radicacion;
	}

	public boolean isTerminado() {
		return Terminado;
	}

	public void setTerminado(boolean terminado) {
		Terminado = terminado;
	}

	public String getNumero_radicado_solucion() {
		return Numero_radicado_solucion;
	}

	public void setNumero_radicado_solucion(String numero_radicado_solucion) {
		Numero_radicado_solucion = numero_radicado_solucion;
	}

	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}
	
	
	
	

}
