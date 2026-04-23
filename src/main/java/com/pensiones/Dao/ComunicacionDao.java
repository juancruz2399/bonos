package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Comunicacion;

@Repository
public interface ComunicacionDao extends JpaRepository<Comunicacion,Long>{

	@Query("SELECT c FROM Comunicacion c "
			+ "INNER JOIN Proyeccion p "
			+ "ON c.proyeccion.id_Proyeccion = p.id_Proyeccion "
			+ "WHERE p.id_Proyeccion=?1 "
			+ "ORDER BY c.id_Comunicacion DESC LIMIT 1")
	public Comunicacion ultimaComunicacion(Long idProyeccion);
}
