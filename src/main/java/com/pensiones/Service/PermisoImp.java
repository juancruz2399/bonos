package com.pensiones.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Entity.Permiso;
import com.pensiones.Dao.PermisoDao;

@Service
public class PermisoImp implements PermisoService{

	@Autowired
	private PermisoDao permisoDao;
	
	@Override
	public List<Permiso> findAll() {
		// TODO Auto-generated method stub
		return (List<Permiso>)permisoDao.findAll();
	}

	@Override
	public List<Permiso> findActivos() {
		// TODO Auto-generated method stub
		return permisoDao.listarActivos();
	}

	@Override
	public Permiso findOne(Long id) {
		// TODO Auto-generated method stub
		return permisoDao.findById(id).orElse(null);
	}

	@Override
	public Optional<Permiso> findByCodigo(String codigo) {
		// TODO Auto-generated method stub
		return permisoDao.buscarPorCodigo(codigo);
	}

	@Override
	public Set<Permiso> findByIds(List<Long> ids) {
		// TODO Auto-generated method stub
		return permisoDao.findByIds(ids);
	}

	@Override
	public Permiso save(Permiso permiso) {
		// TODO Auto-generated method stub
		return permisoDao.save(permiso);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		permisoDao.delete(findOne(id));
	}

}
