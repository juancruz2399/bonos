package com.pensiones.DTO;

public class GraficoMensualDto {

    private String periodo;  // 2025-01
    private String grupo;    // usuario / afp / etc
    private Long total;

    public GraficoMensualDto(String periodo, String grupo, Long total) {
        this.periodo = periodo;
        this.grupo = grupo;
        this.total = total;
    }

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getGrupo() {
		return grupo;
	}

	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}

	public Long getTotal() {
		return total;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
    
    
}
