package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.PrestacionDao;
import com.pensiones.Entity.Prestacion;

@Service
public class PrestacionImp implements PrestacionService{

	@Autowired
	private PrestacionDao prestacionDao;
	
	
	@Override
	public List<Prestacion> listPrestacion() {
		// TODO Auto-generated method stub
		return prestacionDao.findAll();
	}

	@Override
	public Prestacion findOne(Long id) {
		// TODO Auto-generated method stub
		return prestacionDao.findById(id).orElse(null);
	}

	@Override
	public void save(Prestacion prestacion) {
		// TODO Auto-generated method stub
		prestacionDao.save(prestacion);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		prestacionDao.delete(findOne(id));
	}

}
