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
@Table(name = "respuesta")
public class Repuesta implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_respuesta")
	private Long id_Respuesta;
	
	@Column(name ="nombre_respuesta")
	private String Nombre_respuesta;
	
	@Column(name = "descripcion")
	private String Descripcion;
	
	@Column(name = "destinatario")
	private String Destinatario;
	
	@Column(name = "fecha_creacion")
	private Date Fecha_creacion;
	
	@Column(name = "fecha_radicado")
	private Date Fecha_radicado;
	
	@Column(name = "numero_radicado")
	private String Numero_radicado;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;
	
	@JoinColumn(name ="id_verificacion_fk",referencedColumnName ="id_Verificacion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Verificacion verificacion;
	
	@OneToMany(
		    mappedBy = "respuesta",   // nombre del atributo en Quyne
		    cascade = CascadeType.ALL, // guarda/actualiza/elimina Quyne cuando manejas Respuesta
		    fetch = FetchType.LAZY
		)
		private List<Quyne> quynes = new ArrayList<>();


	public Long getId_Respuesta() {
		return id_Respuesta;
	}

	public void setId_Respuesta(Long id_Respuesta) {
		this.id_Respuesta = id_Respuesta;
	}

	public String getNombre_respuesta() {
		return Nombre_respuesta;
	}

	public void setNombre_respuesta(String nombre_respuesta) {
		Nombre_respuesta = nombre_respuesta;
	}

	public String getDescripcion() {
		return Descripcion;
	}

	public void setDescripcion(String descripcion) {
		Descripcion = descripcion;
	}

	public Date getFecha_creacion() {
		return Fecha_creacion;
	}

	public void setFecha_creacion(Date fecha_creacion) {
		Fecha_creacion = fecha_creacion;
	}

	public Date getFecha_radicado() {
		return Fecha_radicado;
	}

	public void setFecha_radicado(Date fecha_radicado) {
		Fecha_radicado = fecha_radicado;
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

	public String getNumero_radicado() {
		return Numero_radicado;
	}

	public void setNumero_radicado(String numero_radicado) {
		Numero_radicado = numero_radicado;
	}

	public Verificacion getVerificacion() {
		return verificacion;
	}

	public void setVerificacion(Verificacion verificacion) {
		this.verificacion = verificacion;
	}

	public String getDestinatario() {
		return Destinatario;
	}

	public void setDestinatario(String destinatario) {
		Destinatario = destinatario;
	}

	public List<Quyne> getQuynes() {
		return quynes;
	}

	public void setQuynes(List<Quyne> quynes) {
		this.quynes = quynes;
	}
	
	

}
