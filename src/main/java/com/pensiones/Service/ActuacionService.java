package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Actuacion;

public interface ActuacionService {

	public List<Actuacion> listActuaciones();
	public Actuacion findOne(Long id);
	public void save(Actuacion actuacion);
	public void delete(Long id);
}
