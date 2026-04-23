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
@Table(name = "prestacion")
public class Prestacion implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_prestacion")
	private Long id_Prestacion;
	
	@Column(name = "nombre")
    private String Nombre;
	
	@JoinColumn(name ="id_area_fk",referencedColumnName ="id_Area")
	@ManyToOne(fetch = FetchType.LAZY)
	private AreaDireccion area;

	public Long getId_Prestacion() {
		return id_Prestacion;
	}

	public void setId_Prestacion(Long id_Prestacion) {
		this.id_Prestacion = id_Prestacion;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public AreaDireccion getArea() {
		return area;
	}

	public void setArea(AreaDireccion area) {
		this.area = area;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}
