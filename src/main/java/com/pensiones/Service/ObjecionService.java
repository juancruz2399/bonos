package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Objecion;

public interface ObjecionService {

	public List<Objecion> listEmpresas();
	public Objecion findOne(Long id);
	public void save(Objecion objecion);
	public void delete(Long id);
	
	public List<Objecion> obsbysolicitud(Long idSolicitud);
	public Objecion obyverificacion(Long idVerificacion);
}
