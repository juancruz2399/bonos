package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.RangoCetilDao;
import com.pensiones.Entity.RangoCetil;

@Service
public class RangoImp implements RangoCetilService{

	@Autowired
	private RangoCetilDao rangoDao;
	
	@Override
	public List<RangoCetil> listRangos() {
		// TODO Auto-generated method stub
		return rangoDao.findAll();
	}

	@Override
	public RangoCetil findOne(Long id) {
		// TODO Auto-generated method stub
		return rangoDao.findById(id).orElse(null);
	}

	@Override
	public void save(RangoCetil rango) {
		// TODO Auto-generated method stub
		rangoDao.save(rango);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		rangoDao.delete(findOne(id));
	}

	@Override
	public List<RangoCetil> listRangosbyCetil(Long idCetil) {
		// TODO Auto-generated method stub
		return rangoDao.rangosxCetil(idCetil);
	}

}
