package com.pensiones.Service;

import java.util.List;
import com.pensiones.Entity.Proyeccion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.ProyeccionDao;

@Service
public class ProyeccionImp implements ProyeccionService {

	@Autowired
	private ProyeccionDao proyeccionDao;
	
	@Override
	public List<Proyeccion> Proyeccion() {
		// TODO Auto-generated method stub
		return proyeccionDao.findAll();
	}

	@Override
	public Proyeccion findOne(Long id) {
		// TODO Auto-generated method stub
		return proyeccionDao.findById(id).orElse(null);
	}

	@Override
	public void save(Proyeccion proyeccion) {
		// TODO Auto-generated method stub
		proyeccionDao.save(proyeccion);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		proyeccionDao.delete(findOne(id));
	}

	@Override
	public List<Proyeccion> proyeccionesnoenviadas() {
		// TODO Auto-generated method stub
		return proyeccionDao.proyeccionessinenviar();
	}

	@Override
	public List<Proyeccion> proyeccionessinaprobar() {
		// TODO Auto-generated method stub
		return proyeccionDao.proyeccionessinaprobar();
	}

	@Override
	public List<Proyeccion> proyeccionesaprobadas() {
		// TODO Auto-generated method stub
		return proyeccionDao.proyeccionesaprobadas();
	}

	@Override
	public boolean solicitudEstaTerminada(Long idSolicitud) {
		// TODO Auto-generated method stub
		return proyeccionDao.solicitudEstaTerminada(idSolicitud);
	}

}
