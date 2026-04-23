package com.pensiones.Entity;

import java.io.Serializable;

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
@Table(name = "actuacion")
public class Actuacion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_actuacion")
	private Long id_Actuacion;
	
	@Column(name = "nombre_actuacion")
	private String Nombre_actuacion;
	
	@JoinColumn(name ="id_direccion_fk",referencedColumnName ="id_Direccion")
	@ManyToOne(fetch = FetchType.LAZY)
	private DireccionPensiones direccion;

	public Long getId_Actuacion() {
		return id_Actuacion;
	}

	public void setId_Actuacion(Long id_Actuacion) {
		this.id_Actuacion = id_Actuacion;
	}

	public String getNombre_actuacion() {
		return Nombre_actuacion;
	}

	public void setNombre_actuacion(String nombre_actuacion) {
		Nombre_actuacion = nombre_actuacion;
	}

	public DireccionPensiones getDireccion() {
		return direccion;
	}

	public void setDireccion(DireccionPensiones direccion) {
		this.direccion = direccion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	

}
