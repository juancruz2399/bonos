package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Proyeccion;

public interface ProyeccionService {

	public List<Proyeccion> Proyeccion();
	public Proyeccion findOne(Long id);
	public void save(Proyeccion proyeccion);
	public void delete(Long id);
	
	public List<Proyeccion> proyeccionesnoenviadas();
	public List<Proyeccion> proyeccionessinaprobar();
	public List<Proyeccion> proyeccionesaprobadas();
	
	public boolean solicitudEstaTerminada(Long idSolicitud);
}
