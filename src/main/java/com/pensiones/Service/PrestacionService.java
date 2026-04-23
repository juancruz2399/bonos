package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Prestacion;

public interface PrestacionService {

	
	public List<Prestacion> listPrestacion();
	public Prestacion findOne(Long id);
	public void save(Prestacion prestacion);
	public void delete(Long id);
}
