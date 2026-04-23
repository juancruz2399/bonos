package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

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
@Table(name = "comunicacion")
public class Comunicacion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_comunicacion")
	private Long id_Comunicacion;
	
	@Column(name = "Numero_resolucion")
	private String Numero_resolucion;
	
	@Column(name = "Numero_radicado")
	private String Numero_radicado;
	
	@Column(name = "Fecha_resolucion")
	private Date Fecha_resolucion;
	
	@Column(name = "valor")
	private double Valor;
	
	@Column(name = "reporte")
	private String Reporte;
	
	@Column(name = "fecha_creacion")
	private Timestamp Fecha_creacion;
	
	@Column(name = "fecha_comunicacion")
	private Date Fecha_comunicacion;
	
	@Column(name = "fecha_actualizacion")
	private Timestamp Fecha_actualizacion;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;
	
	@JoinColumn(name ="id_proyeccion_fk",referencedColumnName ="id_Proyeccion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Proyeccion proyeccion;
	
	
	

	public Long getId_Comunicacion() {
		return id_Comunicacion;
	}

	public void setId_Comunicacion(Long id_Comunicacion) {
		this.id_Comunicacion = id_Comunicacion;
	}

	public String getNumero_resolucion() {
		return Numero_resolucion;
	}

	public void setNumero_resolucion(String numero_resolucion) {
		Numero_resolucion = numero_resolucion;
	}

	public Date getFecha_resolucion() {
		return Fecha_resolucion;
	}

	public void setFecha_resolucion(Date fecha_resolucion) {
		Fecha_resolucion = fecha_resolucion;
	}

	public double getValor() {
		return Valor;
	}

	public void setValor(double valor) {
		Valor = valor;
	}

	
	public String getNumero_radicado() {
		return Numero_radicado;
	}

	public void setNumero_radicado(String numero_radicado) {
		Numero_radicado = numero_radicado;
	}

	public String getReporte() {
		return Reporte;
	}

	public void setReporte(String reporte) {
		Reporte = reporte;
	}

	
	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}

	public Proyeccion getProyeccion() {
		return proyeccion;
	}

	public void setProyeccion(Proyeccion proyeccion) {
		this.proyeccion = proyeccion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Timestamp getFecha_creacion() {
		return Fecha_creacion;
	}

	public void setFecha_creacion(Timestamp fecha_creacion) {
		Fecha_creacion = fecha_creacion;
	}

	public Date getFecha_comunicacion() {
		return Fecha_comunicacion;
	}

	public void setFecha_comunicacion(Date fecha_comunicacion) {
		Fecha_comunicacion = fecha_comunicacion;
	}

	public Timestamp getFecha_actualizacion() {
		return Fecha_actualizacion;
	}

	public void setFecha_actualizacion(Timestamp fecha_actualizacion) {
		Fecha_actualizacion = fecha_actualizacion;
	}
	
	
	
}
