package com.pensiones.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.VerificacionDao;
import com.pensiones.Entity.Verificacion;

@Service
public class VerificacionImp implements VerificacionService{

	@Autowired
	private VerificacionDao verificacionDao;
	
	@Override
	public List<Verificacion> listVerificaciones() {
		// TODO Auto-generated method stub
		return verificacionDao.findAll();
	}

	@Override
	public Verificacion findOne(Long id) {
		// TODO Auto-generated method stub
		return verificacionDao.findById(id).orElse(null);
	}

	@Override
	public void save(Verificacion verificacion) {
		// TODO Auto-generated method stub
		verificacionDao.save(verificacion);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		verificacionDao.delete(findOne(id));
	}

	@Override
	public List<Verificacion> listVerificacionbySolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return verificacionDao.verificacionxSolicitud(idSolicitud);
		
	}
	
	@Override
	public Optional<Verificacion> findBySolicitudAndNombre(Long idSolicitud, String nombre) {
	    return verificacionDao.findBySolicitudAndNombre(idSolicitud, nombre);
	}

}


