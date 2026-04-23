package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.AfpDao;
import com.pensiones.Entity.Afp;

@Service
public class AfpImp implements AfpService{

	@Autowired
	private AfpDao afpDao;
	
	@Override
	public List<Afp> listAfps() {
		// TODO Auto-generated method stub
		return afpDao.findAll();
	}

	@Override
	public Afp findOne(Long id) {
		// TODO Auto-generated method stub
		return afpDao.findById(id).orElse(null);
	}

	@Override
	public void save(Afp afp) {
		// TODO Auto-generated method stub
		afpDao.save(afp);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		afpDao.delete(findOne(id));
	}

	@Override
	public List<Afp> buscarPorNombre(String q) {
		// TODO Auto-generated method stub
		return afpDao.buscarPorNombreLista(q);
	}

}
