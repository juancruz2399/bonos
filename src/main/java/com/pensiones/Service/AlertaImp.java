package com.pensiones.Service;

import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import com.pensiones.DTO.AlertaDto;
import com.pensiones.Dao.AlertaDao;
import com.pensiones.Entity.Alerta;

@Service
public class AlertaImp implements AlertaService{

	@Autowired
    private AlertaDao alertaDao;

    /*
     * LISTAR ALERTAS PENDIENTES
     */
	@Override
	public List<AlertaDto> obtenerAlertasPendientes() {

	    List<Object[]> resultados =
	            alertaDao.obtenerAlertasPendientes();

	    List<AlertaDto> alertas = new ArrayList<>();

	    for (Object[] r : resultados) {

	        LocalDateTime fechaGenerada = null;

	        if (r[4] != null) {
	            fechaGenerada =
	                    ((Timestamp) r[4]).toLocalDateTime();
	        }

	        AlertaDto dto = new AlertaDto(
	                r[0] != null ? ((Number) r[0]).longValue() : null,
	                (String) r[1],
	                (String) r[2],
	                r[3] != null && (Boolean) r[3],
	                fechaGenerada,
	                r[5] != null ? ((Number) r[5]).longValue() : null
	        );

	        alertas.add(dto);
	    }

	    return alertas;
	}

    /*
     * CONTADOR CAMPANA
     */
	@Override
    public Long contarAlertasPendientes(){
        return alertaDao.countByAtendidaFalse();
    }

    /*
     * MARCAR COMO ATENDIDA
     */
	@Override
    public void atenderAlerta(Long id){

        Alerta alerta =
        		alertaDao.findById(id)
                .orElseThrow();

        alerta.setAtendida(true);

        alertaDao.save(alerta);
    }


}
