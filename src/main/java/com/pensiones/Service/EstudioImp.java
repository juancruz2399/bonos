package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.EstudioDao;
import com.pensiones.Entity.Estudio;

@Service
public class EstudioImp implements EstudioService{

	@Autowired
	private EstudioDao estudioDao;
	
	@Override
	public List<Estudio> listEstudios() {
		// TODO Auto-generated method stub
		return estudioDao.findAll();
	}

	@Override
	public Estudio findOne(Long id) {
		// TODO Auto-generated method stub
		return estudioDao.findById(id).orElse(null);
	}

	@Override
	public void save(Estudio estudio) {
		// TODO Auto-generated method stub
		estudioDao.save(estudio);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		estudioDao.delete(findOne(id));
	}

}
