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
@Table(name = "quyne")
public class Quyne implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_quyne")
	private Long id_Quyne;
	
	@Column(name = "quyne")
	private String Quyne;
	
	@Column(name = "fecha_radicacion")
	private Date Fecha_radicacion;
	
	@Column(name = "fecha_recibido")
	private Date Fecha_recibido;
	
	@Column(name = "fecha_asignacion_archivo")
	private Date Fecha_asignacion_archivo;
	
	@Column(name = "fecha_asignacion_personal")
	private Date Fecha_asignacion_personal;
	
	@Column(name = "fecha_vencimiento")
	private Date Fecha_vencimiento;
	
	@Column(name = "fecha_actualizacion")
	private Timestamp Fecha_actualizacion;
	
	@Column(name = "folios")
	private int Folios;
	
	@Column(name = "nuevo")
	private boolean Nuevo;
	
	@Column(name = "asunto")
	private String Asunto;
	
	@Column(name = "estado")
	private String Estado;
	
	@Column(name = "tipo_solicitud")
	private String tipo;
	
	@JoinColumn(name ="id_prestacion_fk",referencedColumnName ="id_Prestacion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Prestacion prestacion;
	
	@JoinColumn(name ="id_usuario_fk",referencedColumnName ="id_Usuario")
	@ManyToOne(fetch = FetchType.LAZY)
	private Usuario usuario;
	
	@JoinColumn(name ="id_responsable_fk",referencedColumnName ="id_Usuario")
	@ManyToOne(fetch = FetchType.LAZY)
	private Usuario responsablereparto;
	
	@JoinColumn(name ="id_empresa_fk",referencedColumnName ="id_Empresa")
	@ManyToOne(fetch = FetchType.LAZY)
	private Empresa empresa;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;
	
	@JoinColumn(name ="id_respuesta_fk",referencedColumnName ="id_Respuesta")
	@ManyToOne(fetch = FetchType.LAZY)
	private Repuesta respuesta;

	public Long getId_Quyne() {
		return id_Quyne;
	}

	public void setId_Quyne(Long id_Quyne) {
		this.id_Quyne = id_Quyne;
	}

	public String getQuyne() {
		return Quyne;
	}

	
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public void setQuyne(String quyne) {
		Quyne = quyne;
	}

	public Date getFecha_radicacion() {
		return Fecha_radicacion;
	}

	public void setFecha_radicacion(Date fecha_radicacion) {
		Fecha_radicacion = fecha_radicacion;
	}

	public Date getFecha_recibido() {
		return Fecha_recibido;
	}

	public void setFecha_recibido(Date fecha_recibido) {
		Fecha_recibido = fecha_recibido;
	}

	public Date getFecha_asignacion_archivo() {
		return Fecha_asignacion_archivo;
	}

	public void setFecha_asignacion_archivo(Date fecha_asignacion_archivo) {
		Fecha_asignacion_archivo = fecha_asignacion_archivo;
	}

	public Date getFecha_asignacion_personal() {
		return Fecha_asignacion_personal;
	}

	public void setFecha_asignacion_personal(Date fecha_asignacion_personal) {
		Fecha_asignacion_personal = fecha_asignacion_personal;
	}

	public Date getFecha_vencimiento() {
		return Fecha_vencimiento;
	}

	public void setFecha_vencimiento(Date fecha_vencimiento) {
		Fecha_vencimiento = fecha_vencimiento;
	}

	public Timestamp getFecha_actualizacion() {
		return Fecha_actualizacion;
	}

	public void setFecha_actualizacion(Timestamp fecha_actualizacion) {
		Fecha_actualizacion = fecha_actualizacion;
	}

	public int getFolios() {
		return Folios;
	}

	public void setFolios(int folios) {
		Folios = folios;
	}

	public boolean isNuevo() {
		return Nuevo;
	}

	public void setNuevo(boolean nuevo) {
		Nuevo = nuevo;
	}

	public String getAsunto() {
		return Asunto;
	}

	public void setAsunto(String asunto) {
		Asunto = asunto;
	}

	public String getEstado() {
		return Estado;
	}

	public void setEstado(String estado) {
		Estado = estado;
	}

	public Prestacion getPrestacion() {
		return prestacion;
	}

	public void setPrestacion(Prestacion prestacion) {
		this.prestacion = prestacion;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Usuario getResponsablereparto() {
		return responsablereparto;
	}

	public void setResponsablereparto(Usuario responsablereparto) {
		this.responsablereparto = responsablereparto;
	}

	public Empresa getEmpresa() {
		return empresa;
	}

	public void setEmpresa(Empresa empresa) {
		this.empresa = empresa;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}

	public Repuesta getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(Repuesta respuesta) {
		this.respuesta = respuesta;
	}
	
	
	
	

}
