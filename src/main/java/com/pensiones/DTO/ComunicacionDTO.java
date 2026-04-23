package com.pensiones.DTO;

import java.time.LocalDate;

public class ComunicacionDTO {

	private Long idComunicacion;
	private Long idSolicitud;
	private LocalDate fechaComunicacion;
	public Long getIdComunicacion() {
		return idComunicacion;
	}
	public void setIdComunicacion(Long idComunicacion) {
		this.idComunicacion = idComunicacion;
	}
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public LocalDate getFechaComunicacion() {
		return fechaComunicacion;
	}
	public void setFechaComunicacion(LocalDate fechaComunicacion) {
		this.fechaComunicacion = fechaComunicacion;
	}
	
	
	
	

}
