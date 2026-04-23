package com.pensiones.DTO;

public class CrearUsuarioDto {

	private String nombre;
    private String apellido;
    private String cedula;
    private String tipoCargoUsuario;
    private int area;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getCedula() {
		return cedula;
	}
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	public String getTipoCargoUsuario() {
		return tipoCargoUsuario;
	}
	public void setTipoCargoUsuario(String tipoCargoUsuario) {
		this.tipoCargoUsuario = tipoCargoUsuario;
	}
	public int getArea() {
		return area;
	}
	public void setArea(int area) {
		this.area = area;
	}
    
    
}
