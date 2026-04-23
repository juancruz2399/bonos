package com.pensiones.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.DTO.RadicadoDTO;
import com.pensiones.Dao.QuyneDao;
import com.pensiones.Dao.SolicitudDao;
import com.pensiones.Entity.Quyne;

@Service
public class QuyneImp implements QuyneService{

	@Autowired
	private QuyneDao quyneDao;
	
	@Autowired
	private SolicitudDao solicitudDao;
	
	@Override
	public List<Quyne> listQuyne() {
		// TODO Auto-generated method stub
		return quyneDao.findAll();
	}

	@Override
	public Quyne findOne(Long id) {
		// TODO Auto-generated method stub
		return quyneDao.findById(id).orElse(null);
	}

	@Override
	public void save(Quyne quyne) {
		// TODO Auto-generated method stub
		quyneDao.save(quyne);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		quyneDao.delete(findOne(id));
	}

	@Override
	public List<Quyne> findBySolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return quyneDao.quynexSolicitud(idSolicitud);
	}

	@Override
	public List<RadicadoDTO> obtenerRadicados(LocalDate inicio, LocalDate fin) {
        List<RadicadoDTO> resultados = new ArrayList<>();

        // Quyne
        for(Object[] row : quyneDao.findRadicadosBetween(inicio, fin)) {
            RadicadoDTO dto = new RadicadoDTO(
                    (String) row[0],
                    row[1] != null ? ((java.sql.Date)row[1]).toLocalDate() : null,
                    row[2] != null ? ((java.sql.Date)row[2]).toLocalDate() : null,
                    row[3] != null ? ((java.sql.Date)row[3]).toLocalDate() : null,
                    row[4] != null ? ((java.sql.Date)row[4]).toLocalDate() : null,
                    row[5] != null ? ((java.sql.Date)row[5]).toLocalDate() : null,
                    row[6] != null ? ((java.sql.Timestamp)row[6]).toLocalDateTime() : null,
                    row[7] != null ? ((Number)row[7]).intValue() : 0,
                    row[8] != null ? (Boolean)row[8] : false,
                    (String) row[9],
                    (String) row[10],
                    (String) row[11],
                    (String) row[12],
                    (String) row[13]
            );
            resultados.add(dto);
        }

        // Solicitud
        for(Object[] row : solicitudDao.findRadicadosBetween(inicio, fin)) {
            RadicadoDTO dto = new RadicadoDTO(
                    (String) row[0],
                    row[1] != null ? ((java.sql.Date)row[1]).toLocalDate() : null,
                    row[2] != null ? ((java.sql.Date)row[2]).toLocalDate() : null,
                    row[3] != null ? ((java.sql.Date)row[3]).toLocalDate() : null,
                    row[4] != null ? ((java.sql.Date)row[4]).toLocalDate() : null,
                    row[5] != null ? ((java.sql.Date)row[5]).toLocalDate() : null,
                    row[6] != null ? ((java.sql.Timestamp)row[6]).toLocalDateTime() : null,
                    row[7] != null ? ((Number)row[7]).intValue() : 0,
                    row[8] != null ? (Boolean)row[8] : false,
                    (String) row[9],
                    (String) row[10],
                    (String) row[11],
                    (String) row[12],
                    (String) row[13]
            );
            resultados.add(dto);
        }

        return resultados;
    }

}
