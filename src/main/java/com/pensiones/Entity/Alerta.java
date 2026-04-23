package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
@Entity
@Table(name = "alerta")
public class Alerta implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_alerta")
	private Long id_Alerta;
	
	@Column(name = "nombre")
    private String Nombre;
	
	@Column(name = "mensaje")
    private String mensaje;

    @Column(name = "tipo")
    private String tipo;

    @Column(name = "atendida")
    private boolean atendida = false;

    @Column(name = "fecha_generada")
    private LocalDateTime fechaGenerada;

    /*
     * RELACION CON SOLICITUD
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud_fk")
    private Solicitud solicitud;

	public Long getId_Alerta() {
		return id_Alerta;
	}

	public void setId_Alerta(Long id_Alerta) {
		this.id_Alerta = id_Alerta;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public boolean isAtendida() {
		return atendida;
	}

	public void setAtendida(boolean atendida) {
		this.atendida = atendida;
	}

	public LocalDateTime getFechaGenerada() {
		return fechaGenerada;
	}

	public void setFechaGenerada(LocalDateTime fechaGenerada) {
		this.fechaGenerada = fechaGenerada;
	}

	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}
	
	
	
	
}
