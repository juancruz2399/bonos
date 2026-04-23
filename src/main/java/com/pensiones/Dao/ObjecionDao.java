package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Objecion;

@Repository
public interface ObjecionDao extends JpaRepository<Objecion,Long>{

	@Query("SELECT o FROM Objecion o "
	        + "INNER JOIN o.solicitud s "
	        + "WHERE s.id_Solicitud = ?1")
	public List<Objecion> objecionxSolicitud(Long idSolicitud);

	// LIMIT no es JPQL — dos opciones:

	// Opción 1 — nativeQuery con LIMIT (recomendada si ya usas PostgreSQL)
	@Query(value = "SELECT o.* FROM objecion o "
	        + "INNER JOIN verificacion v ON o.id_verificacion = v.id_verificacion "
	        + "INNER JOIN solicitud s ON v.id_solicitud = s.id_solicitud "
	        + "WHERE v.id_verificacion = ?1 "
	        + "ORDER BY v.id_verificacion DESC LIMIT 1", nativeQuery = true)
	public Objecion objecionxVerificacion(Long idVerificacion);

}
