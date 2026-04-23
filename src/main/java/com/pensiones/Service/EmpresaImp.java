package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.EmpresaDao;
import com.pensiones.Entity.Empresa;

@Service
public class EmpresaImp implements EmpresaService{

	@Autowired
	private EmpresaDao empresaDao;
	
	@Override
	public List<Empresa> listEmpresas() {
		// TODO Auto-generated method stub
		return empresaDao.findAll();
	}

	@Override
	public Empresa findOne(Long id) {
		// TODO Auto-generated method stub
		return empresaDao.findById(id).orElse(null);
	}

	@Override
	public void save(Empresa empresa) {
		// TODO Auto-generated method stub
		empresaDao.save(empresa);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		empresaDao.delete(findOne(id));
	}

	@Override
	public Empresa findbyNombre(String empresa) {
		// TODO Auto-generated method stub
		return empresaDao.empresaxNombre(empresa);
	}

}
