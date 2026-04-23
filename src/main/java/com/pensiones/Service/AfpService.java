package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Afp;

public interface AfpService {

	public List<Afp> listAfps();
	public Afp findOne(Long id);
	public void save(Afp afp);
	public void delete(Long id);
	public List<Afp> buscarPorNombre(String q);
}
