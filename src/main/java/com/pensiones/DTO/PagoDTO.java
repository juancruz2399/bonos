package com.pensiones.DTO;

import java.time.LocalDate;

public class PagoDTO {

	private Long idProyeccion;     // Para asociar el pago a la proyección
    private Long idPago;
	private LocalDate fechaPago;
    private String medioPago;
    private int vigencia;
    private double valorPagado;
    private String cedula;
    private String nombre;
    private String numeroResolucion;
    
	public Long getIdProyeccion() {
		return idProyeccion;
	}
	public void setIdProyeccion(Long idProyeccion) {
		this.idProyeccion = idProyeccion;
	}
	public LocalDate getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(LocalDate fechaPago) {
		this.fechaPago = fechaPago;
	}
	public String getMedioPago() {
		return medioPago;
	}
	public void setMedioPago(String medioPago) {
		this.medioPago = medioPago;
	}
	public int getVigencia() {
		return vigencia;
	}
	public void setVigencia(int vigencia) {
		this.vigencia = vigencia;
	}
	public double getValorPagado() {
		return valorPagado;
	}
	public void setValorPagado(double valorPagado) {
		this.valorPagado = valorPagado;
	}
	public Long getIdPago() {
		return idPago;
	}
	public void setIdPago(Long idPago) {
		this.idPago = idPago;
	}
	public String getCedula() {
		return cedula;
	}
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNumeroResolucion() {
		return numeroResolucion;
	}
	public void setNumeroResolucion(String numeroResolucion) {
		this.numeroResolucion = numeroResolucion;
	}
    
    
}
