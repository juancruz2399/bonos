package com.pensiones.DTO;

public class RequerimientoDocumentalDTO {

	private String nombre;
    private String tipo_solicitud;
    private boolean entregado;
    private String fecha_requerimiento;
    private Long idSolicitud;
    private String nombrePersona;
    private String numeroDocumentopersona;
    private Long idPersona;
    private String observacion;
    private Long idRequerimiento;
    
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo_solicitud() {
		return tipo_solicitud;
	}
	public void setTipo_solicitud(String tipo_solicitud) {
		this.tipo_solicitud = tipo_solicitud;
	}
	public boolean isEntregado() {
		return entregado;
	}
	public void setEntregado(boolean entregado) {
		this.entregado = entregado;
	}
	public String getFecha_requerimiento() {
		return fecha_requerimiento;
	}
	public void setFecha_requerimiento(String fecha_requerimiento) {
		this.fecha_requerimiento = fecha_requerimiento;
	}
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public String getNombrePersona() {
		return nombrePersona;
	}
	public void setNombrePersona(String nombrePersona) {
		this.nombrePersona = nombrePersona;
	}
	public String getNumeroDocumentopersona() {
		return numeroDocumentopersona;
	}
	public void setNumeroDocumentopersona(String numeroDocumentopersona) {
		this.numeroDocumentopersona = numeroDocumentopersona;
	}
	public Long getIdRequerimiento() {
		return idRequerimiento;
	}
	public void setIdRequerimiento(Long idRequerimiento) {
		this.idRequerimiento = idRequerimiento;
	}
    
    
}
