package com.pensiones.Entity;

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
@Table(name = "requerimiento")
public class RequerimientoDocumental {

private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_requerimiento")
	private Long id_Requerimiento;
	
	@Column(name = "nombre_requerimiento")
	private String Nombre;
	
	@Column(name = "tipo_solicitud")
	private String Tipo_solicitud;
	
	@Column(name = "fecha_requerimiento")
	private Timestamp Fecha_requerimiento;
	
	@Column(name = "fecha_solucion")
	private Timestamp Fecha_solucion;
	
	@Column(name = "entregado")
	private boolean Entregado;
	
	@JoinColumn(name ="id_persona_fk",referencedColumnName ="id_Persona")
	@ManyToOne(fetch = FetchType.LAZY)
	private Persona persona;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;
	

	public Long getId_Requerimiento() {
		return id_Requerimiento;
	}

	public void setId_Requerimiento(Long id_Requerimiento) {
		this.id_Requerimiento = id_Requerimiento;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public Timestamp getFecha_requerimiento() {
		return Fecha_requerimiento;
	}

	public void setFecha_requerimiento(Timestamp fecha_requerimiento) {
		Fecha_requerimiento = fecha_requerimiento;
	}

	public Timestamp getFecha_solucion() {
		return Fecha_solucion;
	}

	public void setFecha_solucion(Timestamp fecha_solucion) {
		Fecha_solucion = fecha_solucion;
	}

	public boolean isEntregado() {
		return Entregado;
	}

	public void setEntregado(boolean entregado) {
		Entregado = entregado;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getTipo_solicitud() {
		return Tipo_solicitud;
	}

	public void setTipo_solicitud(String tipo_solicitud) {
		Tipo_solicitud = tipo_solicitud;
	}

	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}
	
	
	
}
