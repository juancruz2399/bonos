package com.pensiones.DTO;

import java.util.List;


public class AsignacionRolesDto {

    private Long idUsuario;
    private List<RolAccesoDto> roles;
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public List<RolAccesoDto> getRoles() {
		return roles;
	}
	public void setRoles(List<RolAccesoDto> roles) {
		this.roles = roles;
	}

    // getters y setters
    
    
}