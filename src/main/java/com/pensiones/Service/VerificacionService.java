package com.pensiones.Service;

import java.util.List;
import java.util.Optional;

import com.pensiones.Entity.Verificacion;

public interface VerificacionService {

	public List<Verificacion> listVerificaciones();
	public Verificacion findOne(Long id);
	public void save(Verificacion verificacion);
	public void delete(Long id);
	
	public List<Verificacion> listVerificacionbySolicitud(Long idSolicitud);
	
	public Optional<Verificacion> findBySolicitudAndNombre(Long idSolicitud, String nombre);
}
