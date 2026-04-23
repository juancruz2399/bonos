package com.pensiones.DTO;

import java.time.LocalDate;

public class SolcitudDetalleDTO {

	private String documento;
    private String nombrePersona;
    private String usuario;
    private String prestacion;
    private String afp;
    private LocalDate fechaRadicacion;
    private String estado;
    private String qunye;

    // constructor
    public SolcitudDetalleDTO(
            String documento,
            String nombrePersona,
            String usuario,
            String prestacion,
            String afp,
            LocalDate fechaRadicacion,
            String estado,
            String qunye
    ) {
        this.documento = documento;
        this.nombrePersona = nombrePersona;
        this.usuario = usuario;
        this.prestacion = prestacion;
        this.afp = afp;
        this.fechaRadicacion = fechaRadicacion;
        this.estado = estado;
        this.qunye = qunye;
    }

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getNombrePersona() {
		return nombrePersona;
	}

	public void setNombrePersona(String nombrePersona) {
		this.nombrePersona = nombrePersona;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPrestacion() {
		return prestacion;
	}

	public void setPrestacion(String prestacion) {
		this.prestacion = prestacion;
	}

	public String getAfp() {
		return afp;
	}

	public void setAfp(String afp) {
		this.afp = afp;
	}

	public LocalDate getFechaRadicacion() {
		return fechaRadicacion;
	}

	public void setFechaRadicacion(LocalDate fechaRadicacion) {
		this.fechaRadicacion = fechaRadicacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getQunye() {
		return qunye;
	}

	public void setQunye(String qunye) {
		this.qunye = qunye;
	}
    
    
}
