package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.ObjecionDao;
import com.pensiones.Entity.Objecion;

@Service
public class ObjecionImp implements ObjecionService{

	@Autowired
	private ObjecionDao objecionDao;
	
	@Override
	public List<Objecion> listEmpresas() {
		// TODO Auto-generated method stub
		return objecionDao.findAll();
	}

	@Override
	public Objecion findOne(Long id) {
		// TODO Auto-generated method stub
		return objecionDao.findById(id).orElse(null);
	}

	@Override
	public void save(Objecion objecion) {
		// TODO Auto-generated method stub
		objecionDao.save(objecion);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		objecionDao.delete(findOne(id));
	}

	@Override
	public List<Objecion> obsbysolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return objecionDao.objecionxSolicitud(idSolicitud);
	}

	@Override
	public Objecion obyverificacion(Long idVerificacion) {
		// TODO Auto-generated method stub
		return objecionDao.objecionxVerificacion(idVerificacion);
	}

}
