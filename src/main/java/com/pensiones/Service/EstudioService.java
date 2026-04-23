package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Estudio;

public interface EstudioService {

	public List<Estudio> listEstudios();
	public Estudio findOne(Long id);
	public void save(Estudio estudio);
	public void delete(Long id);
}
