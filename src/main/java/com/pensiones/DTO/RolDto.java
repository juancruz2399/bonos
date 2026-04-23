package com.pensiones.DTO;

public class RolDto {

	private Long idRol;
    private String authority;

    public RolDto(Long idRol, String authority) {
        this.idRol = idRol;
        this.authority = authority;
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
    
    
}
