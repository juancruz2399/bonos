package com.pensiones.DTO;

import java.time.LocalDate;

public class VerificacionDTO {

	private Long idVerificacion;
    private Long idSolicitud;
	private String nombreVerificacion;
    private boolean cumple;
    private boolean visto;
    private boolean checklist;
    private boolean confirmacion;
    private String observacion;
    private String numeroRadicado;
    private LocalDate fecha_final;
    private LocalDate fecha_inicio;
    private LocalDate fecha_verificacion;
    private LocalDate fecha_radicacion;
    private LocalDate fecha_ultima_actualizacion;
    
    
    
	public Long getIdVerificacion() {
		return idVerificacion;
	}
	public void setIdVerificacion(Long idVerificacion) {
		this.idVerificacion = idVerificacion;
	}
	public String getNombreVerificacion() {
		return nombreVerificacion;
	}
	public void setNombreVerificacion(String nombreVerificacion) {
		this.nombreVerificacion = nombreVerificacion;
	}
	public boolean isCumple() {
		return cumple;
	}
	public void setCumple(boolean cumple) {
		this.cumple = cumple;
	}
	public boolean isVisto() {
		return visto;
	}
	public void setVisto(boolean visto) {
		this.visto = visto;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public LocalDate getFecha_final() {
		return fecha_final;
	}
	public void setFecha_final(LocalDate fecha_final) {
		this.fecha_final = fecha_final;
	}
	public LocalDate getFecha_inicio() {
		return fecha_inicio;
	}
	public void setFecha_inicio(LocalDate fecha_inicio) {
		this.fecha_inicio = fecha_inicio;
	}
	public LocalDate getFecha_verificacion() {
		return fecha_verificacion;
	}
	public void setFecha_verificacion(LocalDate fecha_verificacion) {
		this.fecha_verificacion = fecha_verificacion;
	}
	public String getNumeroRadicado() {
		return numeroRadicado;
	}
	public void setNumeroRadicado(String numeroRadicado) {
		this.numeroRadicado = numeroRadicado;
	}
	public LocalDate getFecha_radicacion() {
		return fecha_radicacion;
	}
	public void setFecha_radicacion(LocalDate fecha_radicacion) {
		this.fecha_radicacion = fecha_radicacion;
	}
	public boolean isChecklist() {
		return checklist;
	}
	public void setChecklist(boolean checklist) {
		this.checklist = checklist;
	}
	public boolean isConfirmacion() {
		return confirmacion;
	}
	public void setConfirmacion(boolean confirmacion) {
		this.confirmacion = confirmacion;
	}
	public LocalDate getFecha_ultima_actualizacion() {
		return fecha_ultima_actualizacion;
	}
	public void setFecha_ultima_actualizacion(LocalDate fecha_ultima_actualizacion) {
		this.fecha_ultima_actualizacion = fecha_ultima_actualizacion;
	}
    
    
}
