package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.ActuacionDao;
import com.pensiones.Entity.Actuacion;

@Service
public class ActuacionImp implements ActuacionService{

	@Autowired
	private ActuacionDao actuacionDao;
	
	@Override
	public List<Actuacion> listActuaciones() {
		// TODO Auto-generated method stub
		return actuacionDao.findAll();
	}

	@Override
	public Actuacion findOne(Long id) {
		// TODO Auto-generated method stub
		return actuacionDao.findById(id).orElse(null);
	}

	@Override
	public void save(Actuacion actuacion) {
		// TODO Auto-generated method stub
		actuacionDao.save(actuacion);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		actuacionDao.delete(findOne(id));
	}

}
