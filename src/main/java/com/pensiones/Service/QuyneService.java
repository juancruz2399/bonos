package com.pensiones.Service;

import java.time.LocalDate;
import java.util.List;

import com.pensiones.DTO.RadicadoDTO;
import com.pensiones.Entity.Quyne;

public interface QuyneService {

	public List<Quyne> listQuyne();
	public Quyne findOne(Long id);
	public void save(Quyne quyne);
	public void delete(Long id);
	public List<Quyne> findBySolicitud(Long idSolicitud);
	public List<RadicadoDTO> obtenerRadicados(LocalDate inicio, LocalDate fin);
}
