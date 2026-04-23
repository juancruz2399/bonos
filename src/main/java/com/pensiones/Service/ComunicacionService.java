package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Comunicacion;

public interface ComunicacionService {

	public List<Comunicacion> listComunicaciones();
	public Comunicacion findOne(Long id);
	public void save(Comunicacion comunicacion);
	public void delete(Long id);
	
	public Comunicacion lastCbyProyeccion(Long idProyeccion);
}
