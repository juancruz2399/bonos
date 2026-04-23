package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Cetil;

public interface CetilService {

	public List<Cetil> listCetiles();
	public Cetil findOne(Long id);
	public void save(Cetil cetil);
	public void delete(Long id);
	
	public Cetil ultimoCetilxVerificacion(Long idVerificacion);
	public List<Cetil> cetilesporSolicitud(Long idSolicitud);
}
