package com.pensiones.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.pensiones.Entity.Permiso;


public interface PermisoService {
	public List<Permiso> findAll();

	public List<Permiso> findActivos();

	public Permiso findOne(Long id);

	public Optional<Permiso> findByCodigo(String codigo);

	public Set<Permiso> findByIds(List<Long> ids);

	public Permiso save(Permiso permiso);

	public void delete(Long id);
}
