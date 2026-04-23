package com.pensiones.Entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "empresa")
public class Empresa implements Serializable {


	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_empresa")
	private Long id_Empresa;
	
	@Column(name = "nombre_empresa")
	private String Nombre_empresa;

	public Long getId_Empresa() {
		return id_Empresa;
	}

	public void setId_Empresa(Long id_Empresa) {
		this.id_Empresa = id_Empresa;
	}

	public String getNombre_empresa() {
		return Nombre_empresa;
	}

	public void setNombre_empresa(String nombre_empresa) {
		Nombre_empresa = nombre_empresa;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}
