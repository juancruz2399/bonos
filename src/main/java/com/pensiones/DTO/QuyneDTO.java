package com.pensiones.DTO;

public class QuyneDTO {

	private Long idSolicitud;
	private Long idQuyne;
	private String Quyne;
	
	private String asunto;

	public Long getIdSolicitud() {
		return idSolicitud;
	}

	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}

	public Long getIdQuyne() {
		return idQuyne;
	}

	public void setIdQuyne(Long idQuyne) {
		this.idQuyne = idQuyne;
	}

	public String getQuyne() {
		return Quyne;
	}

	public void setQuyne(String quyne) {
		Quyne = quyne;
	}

	public String getAsunto() {
		return asunto;
	}

	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}
	
	
}
