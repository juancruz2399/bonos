package com.pensiones.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.PersonaDao;
import com.pensiones.Entity.Persona;

@Service
public class PersonaImp implements PersonaService{

	@Autowired
	private PersonaDao personaDao;
	
	@Override
	public List<Persona> listPersonas() {
		// TODO Auto-generated method stub
		return personaDao.findAll();
	}

	@Override
	public Persona findOne(Long id) {
		// TODO Auto-generated method stub
		return personaDao.findById(id).orElse(null);
	}

	@Override
	public void save(Persona persona) {
		// TODO Auto-generated method stub
		personaDao.save(persona);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		personaDao.delete(findOne(id));
	}

	@Override
	public void saveAll(List<Persona> personas) {
		// TODO Auto-generated method stub
		personaDao.saveAll(personas);
	}

	@Override
	public List<Persona> buscarPorDocumentoNombre(String query) {
		// TODO Auto-generated method stub
		return personaDao.buscarPorDocumentoONombre(query);
	}

	@Override
	public List<String> findDocumentosRepetidos(List<String> documentos) {
	    return personaDao.findDocumentosRepetidos(documentos);
	}

}
