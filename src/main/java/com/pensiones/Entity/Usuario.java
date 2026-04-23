package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_usuario")
	private Long id_Usuario;
	
	@Column(name = "nombre")
	private String Nombre;
	
	@Column(name = "apellido")
	private String Apellido;
	
	@Column(name = "password")
	private String Password;
	
	@Column(name = "cedula")
	private String Cedula;
	
	@Column(name = "tipo_cargo_usuario")
	private String Tipo_cargo_usuario;
	
	@Column(name = "estado")
	private boolean Estado;
	
	@Column(name = "area")
	private int Area;
	//Area biomedica 1
	
	@Column(name = "ultima_conexion")
	private Timestamp Ultima_conexion;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "user_authority",joinColumns = @JoinColumn(name = "id_usuario_fk"),inverseJoinColumns = @JoinColumn(name = "authority_id"))
	private Set<Autoridad> roles = new HashSet<>();
	
	@JoinColumn(name ="id_direccion_fk",referencedColumnName ="id_Direccion")
	@ManyToOne(fetch = FetchType.LAZY)
	private DireccionPensiones direccion;

	public Long getId_Usuario() {
		return id_Usuario;
	}

	public void setId_Usuario(Long id_Usuario) {
		this.id_Usuario = id_Usuario;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getCedula() {
		return Cedula;
	}

	public void setCedula(String cedula) {
		Cedula = cedula;
	}

	public String getTipo_cargo_usuario() {
		return Tipo_cargo_usuario;
	}

	public void setTipo_cargo_usuario(String tipo_cargo_usuario) {
		Tipo_cargo_usuario = tipo_cargo_usuario;
	}

	public boolean isEstado() {
		return Estado;
	}

	public void setEstado(boolean estado) {
		Estado = estado;
	}

	public int getArea() {
		return Area;
	}

	public void setArea(int area) {
		Area = area;
	}

	public Timestamp getUltima_conexion() {
		return Ultima_conexion;
	}

	public void setUltima_conexion(Timestamp ultima_conexion) {
		Ultima_conexion = ultima_conexion;
	}

	public Set<Autoridad> getRoles() {
		return roles;
	}

	public void setRoles(Set<Autoridad> roles) {
		this.roles = roles;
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
