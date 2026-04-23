package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "eps")
public class Eps implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_eps")
	private Long id_Eps;
	
	@Column(name = "nombre")
    private String Nombre;

    @Column(name = "codigo")
    private String Codigo;

    @Column(name = "nit")
    private String Nit;

    @Column(name = "direccion")
    private String Direccion;

    @Column(name = "telefono")
    private String Telefono;

    @Column(name = "correo_contacto")
    private String CorreoContacto;

    @Column(name = "estado")
    private Boolean Estado = true;
    
  

	public Long getId_Eps() {
		return id_Eps;
	}

	public void setId_Eps(Long id_Eps) {
		this.id_Eps = id_Eps;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getCodigo() {
		return Codigo;
	}

	public void setCodigo(String codigo) {
		Codigo = codigo;
	}

	public String getNit() {
		return Nit;
	}

	public void setNit(String nit) {
		Nit = nit;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}

	public String getTelefono() {
		return Telefono;
	}

	public void setTelefono(String telefono) {
		Telefono = telefono;
	}

	public String getCorreoContacto() {
		return CorreoContacto;
	}

	public void setCorreoContacto(String correoContacto) {
		CorreoContacto = correoContacto;
	}

	public Boolean getEstado() {
		return Estado;
	}

	public void setEstado(Boolean estado) {
		Estado = estado;
	}


    
	
    //
    
    
	

	
	
}
