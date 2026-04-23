package com.pensiones.Entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "afp")
public class Afp implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_afp")
	private Long id_Afp;
	
	@Column(name = "nombre")
    private String Nombre;

    @Column(name = "codigo")
    private String Codigo;

    @Column(name = "nit")
    private String Nit;

    @Column(name = "tipo_fondo")
    private String TipoFondo; // Público o Privado

    @Column(name = "direccion")
    private String Direccion;

    @Column(name = "telefono")
    private String Telefono;
    
    @Column(name = "tipo_bono")
    private String Tipo_bono;
    //remitente
    @Column(name = "afp")
    private boolean Afp;

    @Column(name = "correo_contacto")
    private String CorreoContacto;

	public Long getId_Afp() {
		return id_Afp;
	}

	public void setId_Afp(Long id_Afp) {
		this.id_Afp = id_Afp;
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
	
	

	public boolean isAfp() {
		return Afp;
	}

	public void setAfp(boolean afp) {
		Afp = afp;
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

	public String getTipoFondo() {
		return TipoFondo;
	}

	public void setTipoFondo(String tipoFondo) {
		TipoFondo = tipoFondo;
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

	public String getTipo_bono() {
		return Tipo_bono;
	}

	public void setTipo_bono(String tipo_bono) {
		Tipo_bono = tipo_bono;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
    
    
    
    
    
}
