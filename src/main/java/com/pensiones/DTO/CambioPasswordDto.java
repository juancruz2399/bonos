package com.pensiones.DTO;

import lombok.Data;

@Data
public class CambioPasswordDto {

    private String actual;
    private String nueva;
	public String getActual() {
		return actual;
	}
	public void setActual(String actual) {
		this.actual = actual;
	}
	public String getNueva() {
		return nueva;
	}
	public void setNueva(String nueva) {
		this.nueva = nueva;
	}
    
    
}

