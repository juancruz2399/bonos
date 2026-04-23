package com.pensiones.DTO;

import java.time.LocalDate;
import java.util.List;

public class CetilDTO {

	private Long idVerificacion;
	private Long idEmpresa;
	private Long idSolicitud;
	private Long idCetil;
	
	private LocalDate fechaCetil;
	private String numeroCetil;
	private String observacion;
	private LocalDate fechaRadicado;
	
	private Long idQuyne;
	private List<RangocetilDTO> rangos;
	public Long getIdVerificacion() {
		return idVerificacion;
	}
	public void setIdVerificacion(Long idVerificacion) {
		this.idVerificacion = idVerificacion;
	}
	public Long getIdEmpresa() {
		return idEmpresa;
	}
	public void setIdEmpresa(Long idEmpresa) {
		this.idEmpresa = idEmpresa;
	}
	public LocalDate getFechaCetil() {
		return fechaCetil;
	}
	public void setFechaCetil(LocalDate fechaCetil) {
		this.fechaCetil = fechaCetil;
	}
	public String getNumeroCetil() {
		return numeroCetil;
	}
	public void setNumeroCetil(String numeroCetil) {
		this.numeroCetil = numeroCetil;
	}
	public List<RangocetilDTO> getRangos() {
		return rangos;
	}
	public void setRangos(List<RangocetilDTO> rangos) {
		this.rangos = rangos;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public LocalDate getFechaRadicado() {
		return fechaRadicado;
	}
	public void setFechaRadicado(LocalDate fechaRadicado) {
		this.fechaRadicado = fechaRadicado;
	}
	public Long getIdQuyne() {
		return idQuyne;
	}
	public void setIdQuyne(Long idQuyne) {
		this.idQuyne = idQuyne;
	}
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public Long getIdCetil() {
		return idCetil;
	}
	public void setIdCetil(Long idCetil) {
		this.idCetil = idCetil;
	}
	
	
}
