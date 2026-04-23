package com.pensiones.DTO;

import java.time.LocalDate;

public class SolicitudResumenDTO {

	private Long id;
    private String tipoSolicitud;
    private String estado;
    private String area;
    private String responsable;
    private LocalDate fechaRadicacion;

    public SolicitudResumenDTO(
            Long id,
            String tipoSolicitud,
            String estado,
            String area,
            String responsable,
            LocalDate fechaRadicacion) {

        this.id = id;
        this.tipoSolicitud = tipoSolicitud;
        this.estado = estado;
        this.area = area;
        this.responsable = responsable;
        this.fechaRadicacion = fechaRadicacion;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTipoSolicitud() {
		return tipoSolicitud;
	}

	public void setTipoSolicitud(String tipoSolicitud) {
		this.tipoSolicitud = tipoSolicitud;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getResponsable() {
		return responsable;
	}

	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}

	public LocalDate getFechaRadicacion() {
		return fechaRadicacion;
	}

	public void setFechaRadicacion(LocalDate fechaRadicacion) {
		this.fechaRadicacion = fechaRadicacion;
	}
    
    

}
