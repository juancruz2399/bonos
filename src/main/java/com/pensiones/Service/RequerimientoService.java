package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.RequerimientoDocumental;

public interface RequerimientoService {

	public List<RequerimientoDocumental> listRequerimientos();
	public RequerimientoDocumental findOne(Long id);
	public void save(RequerimientoDocumental requerimiento);
	public void delete(Long id);
	
	public List<RequerimientoDocumental> listarxSolicitud(Long idSolicitud);
}
