package com.pensiones.DTO;

import java.time.LocalDate;

public class RangocetilDTO {
	
	private Long idCetil;
	private Long idRangocetil;
	private LocalDate fecha_inicio;
	private LocalDate fecha_final;
	public Long getIdCetil() {
		return idCetil;
	}
	public void setIdCetil(Long idCetil) {
		this.idCetil = idCetil;
	}
	public Long getIdRangocetil() {
		return idRangocetil;
	}
	public void setIdRangocetil(Long idRangocetil) {
		this.idRangocetil = idRangocetil;
	}
	public LocalDate getFecha_inicio() {
		return fecha_inicio;
	}
	public void setFecha_inicio(LocalDate fecha_inicio) {
		this.fecha_inicio = fecha_inicio;
	}
	public LocalDate getFecha_final() {
		return fecha_final;
	}
	public void setFecha_final(LocalDate fecha_final) {
		this.fecha_final = fecha_final;
	}
	
	
	

}
