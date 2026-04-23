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
@Table(name = "area")
public class AreaDireccion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_area")
	private Long id_Area;
	
	@Column(name = "nombre")
    private String Nombre;
	
	@JoinColumn(name ="id_direccion_fk",referencedColumnName ="id_Direccion")
	@ManyToOne(fetch = FetchType.LAZY)
	private DireccionPensiones direccion;

	public Long getId_Area() {
		return id_Area;
	}

	public void setId_Area(Long id_Area) {
		this.id_Area = id_Area;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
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
