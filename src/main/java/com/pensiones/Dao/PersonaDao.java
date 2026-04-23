package com.pensiones.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Persona;

@Repository
public interface PersonaDao extends JpaRepository<Persona,Long>{

	

	@Query("SELECT p FROM Persona p WHERE p.NumeroDocumento ILIKE CONCAT('%', :query, '%') " +
		       "OR p.PrimerNombre ILIKE CONCAT('%', :query, '%') " +
		       "OR p.PrimerApellido ILIKE CONCAT('%', :query, '%')")
		public List<Persona> buscarPorDocumentoONombre(@Param("query") String query);
	

    @Query("SELECT p FROM Persona p WHERE p.NumeroDocumento = :cedula")
    public Optional<Persona> buscarPorCedula(@Param("cedula") String cedula);

    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Persona p WHERE p.NumeroDocumento = :cedula")
    boolean existePorCedula(@Param("cedula") String cedula);

    @Query("SELECT p.NumeroDocumento FROM Persona p WHERE p.NumeroDocumento IN :documentos")
    List<String> findDocumentosRepetidos(@Param("documentos") List<String> documentos);
}
