package com.pensiones.Service;

import java.util.List;

import com.pensiones.Entity.Persona;

public interface PersonaService {

	public List<Persona> listPersonas();
	public Persona findOne(Long id);
	public void save(Persona persona);
	public void delete(Long id);
	
	public void saveAll(List<Persona> personas);
	public List<Persona> buscarPorDocumentoNombre(String query);

	List<String> findDocumentosRepetidos(List<String> documentos);
	
}
