package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Repuesta;

public interface RespuestaService {

	public List<Repuesta> listRepuestas();
	public Repuesta findOne(Long id);
	public void save(Repuesta respuesta);
	public void delete(Long id);
	
	public List<Repuesta> rtaxSolicitud(Long idSolicitud);
}
