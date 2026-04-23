package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.RequerimientoDao;
import com.pensiones.Entity.RequerimientoDocumental;

@Service
public class RequerimientoImp implements RequerimientoService{

	@Autowired
	private RequerimientoDao requerimientoDao;
	
	@Override
	public List<RequerimientoDocumental> listRequerimientos() {
		// TODO Auto-generated method stub
		return requerimientoDao.findAll();
	}

	@Override
	public RequerimientoDocumental findOne(Long id) {
		// TODO Auto-generated method stub
		return requerimientoDao.findById(id).orElse(null);
	}

	@Override
	public void save(RequerimientoDocumental requerimiento) {
		// TODO Auto-generated method stub
		requerimientoDao.save(requerimiento);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		requerimientoDao.delete(findOne(id));
	}

	@Override
	public List<RequerimientoDocumental> listarxSolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return requerimientoDao.requerimientoxSolicitud(idSolicitud);
	}

}
