package com.pensiones.Service;

import java.util.List;


import com.pensiones.Entity.Empresa;

public interface EmpresaService{

	public List<Empresa> listEmpresas();
	public Empresa findOne(Long id);
	public void save(Empresa empresa);
	public void delete(Long id);
	
	public Empresa findbyNombre(String empresa);
}
