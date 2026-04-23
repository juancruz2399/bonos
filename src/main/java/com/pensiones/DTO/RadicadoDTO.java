package com.pensiones.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class RadicadoDTO {

	
	  private String quyne;
	    private LocalDate fechaRadicacion;
	    private LocalDate fechaRecibido;
	    private LocalDate fechaAsignacionArchivo;
	    private LocalDate fechaAsignacionPersonal;
	    private LocalDate fechaVencimiento;
	    private LocalDateTime fechaActualizacion; // para timestamp
	    private int folios;
	    private boolean nuevo;
	    private String asunto;
	    private String estado;
	    private String usuario;
	    private String responsableReparto;
	    private String prestacion;

	    // Constructor
	    public RadicadoDTO(String quyne, LocalDate fechaRadicacion, LocalDate fechaRecibido,
	                       LocalDate fechaAsignacionArchivo, LocalDate fechaAsignacionPersonal,
	                       LocalDate fechaVencimiento, LocalDateTime fechaActualizacion,
	                       int folios, boolean nuevo, String asunto, String estado,
	                       String usuario, String responsableReparto, String prestacion) {
	        this.quyne = quyne;
	        this.fechaRadicacion = fechaRadicacion;
	        this.fechaRecibido = fechaRecibido;
	        this.fechaAsignacionArchivo = fechaAsignacionArchivo;
	        this.fechaAsignacionPersonal = fechaAsignacionPersonal;
	        this.fechaVencimiento = fechaVencimiento;
	        this.fechaActualizacion = fechaActualizacion;
	        this.folios = folios;
	        this.nuevo = nuevo;
	        this.asunto = asunto;
	        this.estado = estado;
	        this.usuario = usuario;
	        this.responsableReparto = responsableReparto;
	        this.prestacion = prestacion;
	    }

		public String getQuyne() {
			return quyne;
		}

		public void setQuyne(String quyne) {
			this.quyne = quyne;
		}

		public LocalDate getFechaRadicacion() {
			return fechaRadicacion;
		}

		public void setFechaRadicacion(LocalDate fechaRadicacion) {
			this.fechaRadicacion = fechaRadicacion;
		}

		public LocalDate getFechaRecibido() {
			return fechaRecibido;
		}

		public void setFechaRecibido(LocalDate fechaRecibido) {
			this.fechaRecibido = fechaRecibido;
		}

		public LocalDate getFechaAsignacionArchivo() {
			return fechaAsignacionArchivo;
		}

		public void setFechaAsignacionArchivo(LocalDate fechaAsignacionArchivo) {
			this.fechaAsignacionArchivo = fechaAsignacionArchivo;
		}

		public LocalDate getFechaAsignacionPersonal() {
			return fechaAsignacionPersonal;
		}

		public void setFechaAsignacionPersonal(LocalDate fechaAsignacionPersonal) {
			this.fechaAsignacionPersonal = fechaAsignacionPersonal;
		}

		public LocalDate getFechaVencimiento() {
			return fechaVencimiento;
		}

		public void setFechaVencimiento(LocalDate fechaVencimiento) {
			this.fechaVencimiento = fechaVencimiento;
		}

		public LocalDateTime getFechaActualizacion() {
			return fechaActualizacion;
		}

		public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
			this.fechaActualizacion = fechaActualizacion;
		}

		public int getFolios() {
			return folios;
		}

		public void setFolios(int folios) {
			this.folios = folios;
		}

		public boolean isNuevo() {
			return nuevo;
		}

		public void setNuevo(boolean nuevo) {
			this.nuevo = nuevo;
		}

		public String getAsunto() {
			return asunto;
		}

		public void setAsunto(String asunto) {
			this.asunto = asunto;
		}

		public String getEstado() {
			return estado;
		}

		public void setEstado(String estado) {
			this.estado = estado;
		}

		public String getUsuario() {
			return usuario;
		}

		public void setUsuario(String usuario) {
			this.usuario = usuario;
		}

		public String getResponsableReparto() {
			return responsableReparto;
		}

		public void setResponsableReparto(String responsableReparto) {
			this.responsableReparto = responsableReparto;
		}

		public String getPrestacion() {
			return prestacion;
		}

		public void setPrestacion(String prestacion) {
			this.prestacion = prestacion;
		}
	    
	    
}
