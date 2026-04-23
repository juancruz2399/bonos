package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.RespuestaDao;
import com.pensiones.Entity.Repuesta;

@Service
public class RespuestaImp implements RespuestaService{

	@Autowired
	private RespuestaDao respuestaDao;
	
	@Override
	public List<Repuesta> listRepuestas() {
		// TODO Auto-generated method stub
		return respuestaDao.findAll();
	}

	@Override
	public Repuesta findOne(Long id) {
		// TODO Auto-generated method stub
		return respuestaDao.findById(id).orElse(null);
	}

	@Override
	public void save(Repuesta respuesta) {
		// TODO Auto-generated method stub
		respuestaDao.save(respuesta);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		respuestaDao.delete(findOne(id));
	}

	@Override
	public List<Repuesta> rtaxSolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return respuestaDao.respuestaxSolicitud(idSolicitud);
	}

}
