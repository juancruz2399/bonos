package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.CetilDao;
import com.pensiones.Entity.Cetil;

@Service
public class CetilImp implements CetilService{
	
	@Autowired
	private CetilDao cetilDao;

	@Override
	public List<Cetil> listCetiles() {
		// TODO Auto-generated method stub
		return cetilDao.findAll();
	}

	@Override
	public Cetil findOne(Long id) {
		// TODO Auto-generated method stub
		return cetilDao.findById(id).orElse(null);
	}

	@Override
	public void save(Cetil cetil) {
		// TODO Auto-generated method stub
		cetilDao.save(cetil);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		cetilDao.delete(findOne(id));
	}

	@Override
	public Cetil ultimoCetilxVerificacion(Long idVerificacion) {
		// TODO Auto-generated method stub
		return cetilDao.ultimaCetilVerificacion(idVerificacion);
	}

	@Override
	public List<Cetil> cetilesporSolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return cetilDao.cetilxSolicitud(idSolicitud);
	}

}
