package com.pensiones.DTO;

import java.time.LocalDate;
import java.util.List;

public class RespuestaDTO {
	
	private Long idSolicitud;
	private Long idRespuesta;
	private String nombre;
	private LocalDate fechaRadicado;
	private String numeroRadicado;
	private Long idVerificacion;
	private String destinatario;
	private List<Long> quynes;
	private List<QuyneDTO> asuntos;
	
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public LocalDate getFechaRadicado() {
		return fechaRadicado;
	}
	public void setFechaRadicado(LocalDate fechaRadicado) {
		this.fechaRadicado = fechaRadicado;
	}
	public String getNumeroRadicado() {
		return numeroRadicado;
	}
	public void setNumeroRadicado(String numeroRadicado) {
		this.numeroRadicado = numeroRadicado;
	}
	public Long getIdVerificacion() {
		return idVerificacion;
	}
	public void setIdVerificacion(Long idVerificacion) {
		this.idVerificacion = idVerificacion;
	}
	public String getDestinatario() {
		return destinatario;
	}
	public void setDestinatario(String destinatario) {
		this.destinatario = destinatario;
	}
	public List<Long> getQuynes() {
		return quynes;
	}
	public void setQuynes(List<Long> quynes) {
		this.quynes = quynes;
	}
	public Long getIdRespuesta() {
		return idRespuesta;
	}
	public void setIdRespuesta(Long idRespuesta) {
		this.idRespuesta = idRespuesta;
	}
	public List<QuyneDTO> getAsuntos() {
		return asuntos;
	}
	public void setAsuntos(List<QuyneDTO> asuntos) {
		this.asuntos = asuntos;
	}
	
	
	

}
