package com.pensiones.DTO;


public class RolAccesoDto {

	private Long idRol;
    private String authority;
    private boolean asignado;

    public RolAccesoDto(Long idRol, String authority, boolean asignado) {
        this.idRol = idRol;
        this.authority = authority;
        this.asignado = asignado;
    }

	public Long getIdRol() {
		return idRol;
	}

	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}

	public String getAuthority() {
		return authority;
	}

	public void setAuthority(String authority) {
		this.authority = authority;
	}

	public boolean isAsignado() {
		return asignado;
	}

	public void setAsignado(boolean asignado) {
		this.asignado = asignado;
	}
    
    
}