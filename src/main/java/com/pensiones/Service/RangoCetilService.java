package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.RangoCetil;

public interface RangoCetilService {

	public List<RangoCetil> listRangos();
	public RangoCetil findOne(Long id);
	public void save(RangoCetil rango);
	public void delete(Long id);
	public List<RangoCetil> listRangosbyCetil(Long idCetil);
}
