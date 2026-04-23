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
@Table(name = "municipio")
public class Municipio implements Serializable {

private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_municipio")
	private Long id_Municipio;
	
	@Column(name = "nombre")
	private String Nombre;
	
	@JoinColumn(name ="id_departamento_fk",referencedColumnName ="id_Departamento")
	@ManyToOne(fetch = FetchType.LAZY)
	private Departamento departamento;

	public Long getId_Municipio() {
		return id_Municipio;
	}

	public void setId_Municipio(Long id_Municipio) {
		this.id_Municipio = id_Municipio;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public Departamento getDepartamento() {
		return departamento;
	}

	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
}
