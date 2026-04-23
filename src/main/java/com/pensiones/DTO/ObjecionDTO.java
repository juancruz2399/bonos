package com.pensiones.DTO;

import java.time.LocalDate;

public class ObjecionDTO {
	
	private Long idObjecion;
	private Long idVerificacion;
	private Long idSolicitud;
	private Long idActuacion;
	private LocalDate fechaObjecion;
	private String observacion;
	private String numeroRadicado;
	private LocalDate fechaRespuesta;
	private String numeroRadicadoRespuesta;
	private String descripcionSolucion;
	private String nombreActuacion;
	private boolean terminado;
	
	public Long getIdObjecion() {
		return idObjecion;
	}
	public void setIdObjecion(Long idObjecion) {
		this.idObjecion = idObjecion;
	}
	public Long getIdVerificacion() {
		return idVerificacion;
	}
	public void setIdVerificacion(Long idVerificacion) {
		this.idVerificacion = idVerificacion;
	}
	public Long getIdActuacion() {
		return idActuacion;
	}
	public void setIdActuacion(Long idActuacion) {
		this.idActuacion = idActuacion;
	}
	public LocalDate getFechaObjecion() {
		return fechaObjecion;
	}
	public void setFechaObjecion(LocalDate fechaObjecion) {
		this.fechaObjecion = fechaObjecion;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public String getNumeroRadicado() {
		return numeroRadicado;
	}
	public void setNumeroRadicado(String numeroRadicado) {
		this.numeroRadicado = numeroRadicado;
	}
	public LocalDate getFechaRespuesta() {
		return fechaRespuesta;
	}
	public void setFechaRespuesta(LocalDate fechaRespuesta) {
		this.fechaRespuesta = fechaRespuesta;
	}
	public String getNumeroRadicadoRespuesta() {
		return numeroRadicadoRespuesta;
	}
	public void setNumeroRadicadoRespuesta(String numeroRadicadoRespuesta) {
		this.numeroRadicadoRespuesta = numeroRadicadoRespuesta;
	}
	public String getDescripcionSolucion() {
		return descripcionSolucion;
	}
	public void setDescripcionSolucion(String descripcionSolucion) {
		this.descripcionSolucion = descripcionSolucion;
	}
	public boolean isTerminado() {
		return terminado;
	}
	public void setTerminado(boolean terminado) {
		this.terminado = terminado;
	}
	public String getNombreActuacion() {
		return nombreActuacion;
	}
	public void setNombreActuacion(String nombreActuacion) {
		this.nombreActuacion = nombreActuacion;
	}
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	

	
}
