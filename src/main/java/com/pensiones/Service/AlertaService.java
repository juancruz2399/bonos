package com.pensiones.Service;
import java.util.List;

import com.pensiones.DTO.AlertaDto;
import com.pensiones.Entity.Alerta;

public interface AlertaService {
	
	public List<AlertaDto> obtenerAlertasPendientes();
	
	public Long contarAlertasPendientes();
	
	public void atenderAlerta(Long id);

}
