package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Proyeccion;


@Repository
public interface ProyeccionDao extends JpaRepository<Proyeccion,Long>{

	@Query("SELECT p FROM Proyeccion p "
			+ "WHERE p.Terminado IS NOT TRUE AND p.Enviado IS NOT TRUE")
	public List<Proyeccion> proyeccionessinenviar();
	
	@Query("SELECT p FROM Proyeccion p "
	        + "WHERE p.Terminado IS NOT TRUE AND p.Enviado IS TRUE "
	        + "AND (p.Fecha_aprobacion IS NULL OR p.Fechafirmahacienda IS NULL)")
	public List<Proyeccion> proyeccionessinaprobar();
	
	@Query("SELECT p FROM Proyeccion p "
			+ "WHERE p.Fecha_aprobacion IS NOT NULL AND p.Fechafirmahacienda IS NOT NULL")
	public List<Proyeccion> proyeccionesaprobadas();
	
	@Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
	           "FROM Proyeccion p " +
	           "WHERE p.solicitud.id_Solicitud = :idSolicitud " +
	           "AND p.Terminado = true")
	 boolean existsSolicitudTerminada(@Param("idSolicitud") Long idSolicitud);
	
	 @Query("SELECT p FROM Proyeccion p " +
	        "WHERE p.solicitud.id_Solicitud = :idSolicitud " +
	        "AND p.Terminado = false")
	 List<Proyeccion> findProyeccionesActivasBySolicitud(@Param("idSolicitud") Long idSolicitud);
	 
	 @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END " +
	           "FROM Proyeccion p " +
	           "WHERE p.solicitud.id_Solicitud = :idSolicitud " +
	           "AND p.Terminado = true")
	    boolean solicitudEstaTerminada(@Param("idSolicitud") Long idSolicitud);

	

	
}
