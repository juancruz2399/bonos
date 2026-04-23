package com.pensiones.DTO;

public class ResumenDto {

    private String etiqueta;
    private long radicadas;
    private long asignadas;
    private long tramite;
    private long resueltas;
    private long redimidas;
    private long anuladas;

    public ResumenDto(String etiqueta,
                      long radicadas,
                      long asignadas,
                      long tramite,
                      long resueltas,
                      long redimidas,
                      long anuladas) {

        this.etiqueta = etiqueta;
        this.radicadas = radicadas;
        this.asignadas = asignadas;
        this.tramite = tramite;
        this.resueltas = resueltas;
        this.redimidas = redimidas;
        this.anuladas = anuladas;
    }

	public String getEtiqueta() {
		return etiqueta;
	}

	public void setEtiqueta(String etiqueta) {
		this.etiqueta = etiqueta;
	}

	public long getRadicadas() {
		return radicadas;
	}

	public void setRadicadas(long radicadas) {
		this.radicadas = radicadas;
	}

	public long getAsignadas() {
		return asignadas;
	}

	public void setAsignadas(long asignadas) {
		this.asignadas = asignadas;
	}

	public long getTramite() {
		return tramite;
	}

	public void setTramite(long tramite) {
		this.tramite = tramite;
	}

	public long getResueltas() {
		return resueltas;
	}

	public void setResueltas(long resueltas) {
		this.resueltas = resueltas;
	}

	public long getRedimidas() {
		return redimidas;
	}

	public void setRedimidas(long redimidas) {
		this.redimidas = redimidas;
	}

	public long getAnuladas() {
		return anuladas;
	}

	public void setAnuladas(long anuladas) {
		this.anuladas = anuladas;
	}

    // getters
    
    
    
}

