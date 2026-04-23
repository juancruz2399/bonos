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
@Table(name = "proyeccion")
public class Proyeccion implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_proyeccion")
	private Long id_Proyeccion;

	@Column(name = "checklistfirmas")
	private String Checklistfirmas;
	
	@Column(name = "fecha_aprobacion")
	private Date Fecha_aprobacion;
	
	@Column(name = "fechafirmasdireccion")
	private Date Fechafirmasdireccion;
	
	@Column(name = "fechafirmajuridica")
	private Date Fechafirmajuridica;
	
	@Column(name = "fechafirmatecnica")
	private Date Fechafirmatecnica;
	
	@Column(name = "fechafirmacoordinacion")
	private Date Fechafirmacoordinacion;
	
	@Column(name = "fechafirmahacienda")
	private Date Fechafirmahacienda;
	
	@Column(name = "numero_resolucion")
	private String Numero_resolucion;
	
	@Column(name = "valor_resolucion")
	private double Valor_resolucion;
	
	@Column(name = "fecha_resolucion")
	private Date Fecha_resolucion;
	
	@Column(name = "reporte_plataforma")
	private boolean Reporte_plataforma;
	
	@Column(name = "acto_administrativo")
	private boolean Acto_administrativo;
	
	@Column(name = "fecha_acto_administrativo")
	private Date Fecha_acto_administrativo;
	
	@Column(name = "fecha_reporte_plataforma")
	private Date Fecha_reporte_plataforma;
	
	@Column(name = "fecha_capitalizacion")
	private Date Fecha_capitalizacion;
	
	@Column(name = "valor_capitalizacion")
	private double Valor_capitalizacion;
	
	@Column(name = "expediente")
	private boolean Expediente;
	
	@Column(name = "enviado")
	private boolean Enviado;//envio profesional
	
	@Column(name = "terminado")
	private boolean Terminado;
	
	@Column(name = "redimido")
	private boolean Redimido;
	
	@Column(name = "tipo_resolucion")
	private String Tipo_resolucion;
	
	@Column(name = "fecha_actualizacion")
	private Date Fecha_actualizacion;
	
	@Column(name = "fecha_drive")
	private Date Fecha_drive;
	
	
	
	@Column(name = "estado")
	private String Estado;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;

	public Long getId_Proyeccion() {
		return id_Proyeccion;
	}

	public void setId_Proyeccion(Long id_Proyeccion) {
		this.id_Proyeccion = id_Proyeccion;
	}

	public String getChecklistfirmas() {
		return Checklistfirmas;
	}

	public void setChecklistfirmas(String checklistfirmas) {
		Checklistfirmas = checklistfirmas;
	}

	public Date getFecha_aprobacion() {
		return Fecha_aprobacion;
	}

	public void setFecha_aprobacion(Date fecha_aprobacion) {
		Fecha_aprobacion = fecha_aprobacion;
	}

	public Date getFechafirmasdireccion() {
		return Fechafirmasdireccion;
	}

	public void setFechafirmasdireccion(Date fechafirmasdireccion) {
		Fechafirmasdireccion = fechafirmasdireccion;
	}

	public Date getFechafirmahacienda() {
		return Fechafirmahacienda;
	}

	public void setFechafirmahacienda(Date fechafirmahacienda) {
		Fechafirmahacienda = fechafirmahacienda;
	}

	public String getEstado() {
		return Estado;
	}

	public void setEstado(String estado) {
		Estado = estado;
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

	public String getNumero_resolucion() {
		return Numero_resolucion;
	}

	public void setNumero_resolucion(String numero_resolucion) {
		Numero_resolucion = numero_resolucion;
	}

	public double getValor_resolucion() {
		return Valor_resolucion;
	}

	public void setValor_resolucion(double valor_resolucion) {
		Valor_resolucion = valor_resolucion;
	}

	public Date getFecha_resolucion() {
		return Fecha_resolucion;
	}

	public void setFecha_resolucion(Date fecha_resolucion) {
		Fecha_resolucion = fecha_resolucion;
	}

	public boolean isReporte_plataforma() {
		return Reporte_plataforma;
	}

	public void setReporte_plataforma(boolean reporte_plataforma) {
		Reporte_plataforma = reporte_plataforma;
	}

	public boolean isActo_administrativo() {
		return Acto_administrativo;
	}

	public void setActo_administrativo(boolean acto_administrativo) {
		Acto_administrativo = acto_administrativo;
	}

	public Date getFecha_acto_administrativo() {
		return Fecha_acto_administrativo;
	}

	public void setFecha_acto_administrativo(Date fecha_acto_administrativo) {
		Fecha_acto_administrativo = fecha_acto_administrativo;
	}

	public Date getFecha_capitalizacion() {
		return Fecha_capitalizacion;
	}

	public void setFecha_capitalizacion(Date fecha_capitalizacion) {
		Fecha_capitalizacion = fecha_capitalizacion;
	}

	public double getValor_capitalizacion() {
		return Valor_capitalizacion;
	}

	public void setValor_capitalizacion(double valor_capitalizacion) {
		Valor_capitalizacion = valor_capitalizacion;
	}

	public boolean isExpediente() {
		return Expediente;
	}

	public void setExpediente(boolean expediente) {
		Expediente = expediente;
	}

	public String getTipo_resolucion() {
		return Tipo_resolucion;
	}

	public void setTipo_resolucion(String tipo_resolucion) {
		Tipo_resolucion = tipo_resolucion;
	}

	public Date getFecha_actualizacion() {
		return Fecha_actualizacion;
	}

	public void setFecha_actualizacion(Date fecha_actualizacion) {
		Fecha_actualizacion = fecha_actualizacion;
	}

	public Date getFecha_drive() {
		return Fecha_drive;
	}

	public void setFecha_drive(Date fecha_drive) {
		Fecha_drive = fecha_drive;
	}

	public boolean isEnviado() {
		return Enviado;
	}

	public void setEnviado(boolean enviado) {
		Enviado = enviado;
	}

	public boolean isTerminado() {
		return Terminado;
	}

	public void setTerminado(boolean terminado) {
		Terminado = terminado;
	}

	public boolean isRedimido() {
		return Redimido;
	}

	public void setRedimido(boolean redimido) {
		Redimido = redimido;
	}

	public Date getFechafirmajuridica() {
		return Fechafirmajuridica;
	}

	public void setFechafirmajuridica(Date fechafirmajuridica) {
		Fechafirmajuridica = fechafirmajuridica;
	}

	public Date getFechafirmatecnica() {
		return Fechafirmatecnica;
	}

	public void setFechafirmatecnica(Date fechafirmatecnica) {
		Fechafirmatecnica = fechafirmatecnica;
	}

	public Date getFechafirmacoordinacion() {
		return Fechafirmacoordinacion;
	}

	public void setFechafirmacoordinacion(Date fechafirmacoordinacion) {
		Fechafirmacoordinacion = fechafirmacoordinacion;
	}

	public Date getFecha_reporte_plataforma() {
		return Fecha_reporte_plataforma;
	}

	public void setFecha_reporte_plataforma(Date fecha_reporte_plataforma) {
		Fecha_reporte_plataforma = fecha_reporte_plataforma;
	}
	
	
	
	
}
