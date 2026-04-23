package com.pensiones.DTO;

public class ResumenSolicitudDTO {

	
	private String label;   // usuario / prestación / afp
    private Long total;

    public ResumenSolicitudDTO(String label, Long total) {
        this.label = label;
        this.total = total;
    }

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public Long getTotal() {
		return total;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
    
    
}
