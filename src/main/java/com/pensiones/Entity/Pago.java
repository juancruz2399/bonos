package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pago")
public class Pago implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_pago")
	private Long id_Pago;
	
	@Column(name = "valor")
	private double Valor;
	
	@Column(name = "fecha_pago")
	private Date Fecha_pago;
	
	@Column(name = "numero_oficio")
	private String Numero_oficio;
	
	@Column(name = "valor_fonpet")
	private double Valor_fonpet;
	
	@Column(name = "redimido_fonpet")
	private boolean Redimido_fonpet;
	
	@Column(name = "medio_pago")
	private String Medio_pago;
	
	@Column(name = "vigencia")
	private int Vigencia;
	
	@Column(name = "estado")
	private String Estado;
	
	@Column(name = "intereses")
	private double Intereses;
	
	@Column(name = "fondo")
	private String Fondo;
	
	@JoinColumn(name ="id_solicitud_fk",referencedColumnName ="id_Solicitud")
	@ManyToOne(fetch = FetchType.LAZY)
	private Solicitud solicitud;

	@JoinColumn(name ="id_proyeccion_fk",referencedColumnName ="id_Proyeccion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Proyeccion proyeccion;

	public Long getId_Pago() {
		return id_Pago;
	}

	public void setId_Pago(Long id_Pago) {
		this.id_Pago = id_Pago;
	}

	public double getValor() {
		return Valor;
	}

	public void setValor(double valor) {
		Valor = valor;
	}

	public Date getFecha_pago() {
		return Fecha_pago;
	}

	public void setFecha_pago(Date fecha_pago) {
		Fecha_pago = fecha_pago;
	}

	public String getNumero_oficio() {
		return Numero_oficio;
	}

	public void setNumero_oficio(String numero_oficio) {
		Numero_oficio = numero_oficio;
	}

	public double getValor_fonpet() {
		return Valor_fonpet;
	}

	public void setValor_fonpet(double valor_fonpet) {
		Valor_fonpet = valor_fonpet;
	}

	public boolean isRedimido_fonpet() {
		return Redimido_fonpet;
	}

	public void setRedimido_fonpet(boolean redimido_fonpet) {
		Redimido_fonpet = redimido_fonpet;
	}

	public String getFondo() {
		return Fondo;
	}

	public void setFondo(String fondo) {
		Fondo = fondo;
	}

	public Solicitud getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Solicitud solicitud) {
		this.solicitud = solicitud;
	}

	public Proyeccion getProyeccion() {
		return proyeccion;
	}

	public void setProyeccion(Proyeccion proyeccion) {
		this.proyeccion = proyeccion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getMedio_pago() {
		return Medio_pago;
	}

	public void setMedio_pago(String medio_pago) {
		Medio_pago = medio_pago;
	}

	public int getVigencia() {
		return Vigencia;
	}

	public void setVigencia(int vigencia) {
		Vigencia = vigencia;
	}

	public String getEstado() {
		return Estado;
	}

	public void setEstado(String estado) {
		Estado = estado;
	}

	public double getIntereses() {
		return Intereses;
	}

	public void setIntereses(double intereses) {
		Intereses = intereses;
	}
	
	
	
	
	
	

}
