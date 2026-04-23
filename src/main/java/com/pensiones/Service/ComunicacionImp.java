package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.ComunicacionDao;
import com.pensiones.Entity.Comunicacion;

@Service
public class ComunicacionImp implements ComunicacionService{

	@Autowired
	private ComunicacionDao comunicacionDao;
	
	@Override
	public List<Comunicacion> listComunicaciones() {
		// TODO Auto-generated method stub
		return comunicacionDao.findAll();
	}

	@Override
	public Comunicacion findOne(Long id) {
		// TODO Auto-generated method stub
		return comunicacionDao.findById(id).orElse(null);
	}

	@Override
	public void save(Comunicacion comunicacion) {
		// TODO Auto-generated method stub
		comunicacionDao.save(comunicacion);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		comunicacionDao.delete(findOne(id));
	}

	@Override
	public Comunicacion lastCbyProyeccion(Long idProyeccion) {
		// TODO Auto-generated method stub
		return comunicacionDao.ultimaComunicacion(idProyeccion);
	}

}
