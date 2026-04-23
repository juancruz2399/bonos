package com.pensiones.DTO;

import java.util.List;

public class UsuarioDTO {
	
	public Long idUsuario;
	public String nombre;
	public String cedula;
	public List<AuthDTO> roles;
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCedula() {
		return cedula;
	}
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	public List<AuthDTO> getRoles() {
		return roles;
	}
	public void setRoles(List<AuthDTO> roles) {
		this.roles = roles;
	}
	
	
	
}
