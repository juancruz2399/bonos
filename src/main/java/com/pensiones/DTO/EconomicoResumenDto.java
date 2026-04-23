package com.pensiones.DTO;

public class EconomicoResumenDto {

    private double totalActualizacion;
    private double totalCapitalizacion;
    private double promedio;
    private long conValor;

    public EconomicoResumenDto(double a, double c, double p, long cv){
        this.totalActualizacion = a;
        this.totalCapitalizacion = c;
        this.promedio = p;
        this.conValor = cv;
    }

	public double getTotalActualizacion() {
		return totalActualizacion;
	}

	public void setTotalActualizacion(double totalActualizacion) {
		this.totalActualizacion = totalActualizacion;
	}

	public double getTotalCapitalizacion() {
		return totalCapitalizacion;
	}

	public void setTotalCapitalizacion(double totalCapitalizacion) {
		this.totalCapitalizacion = totalCapitalizacion;
	}

	public double getPromedio() {
		return promedio;
	}

	public void setPromedio(double promedio) {
		this.promedio = promedio;
	}

	public long getConValor() {
		return conValor;
	}

	public void setConValor(long conValor) {
		this.conValor = conValor;
	}

    // getters
    
    
}
