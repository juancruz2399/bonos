package com.pensiones.DTO;

public class EconomicoGraficoDto {

	private String label;
    private double impacto;
    private double backlog;

    public EconomicoGraficoDto(String l,double i,double b){
        this.label=l;
        this.impacto=i;
        this.backlog=b;
    }

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public double getImpacto() {
		return impacto;
	}

	public void setImpacto(double impacto) {
		this.impacto = impacto;
	}

	public double getBacklog() {
		return backlog;
	}

	public void setBacklog(double backlog) {
		this.backlog = backlog;
	}
    
    
}
