package com.pensiones.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Verificacion;

@Repository
public interface VerificacionDao extends JpaRepository<Verificacion,Long>{

	@Query("SELECT v FROM Verificacion v "
	        + "INNER JOIN v.solicitud s "
	        + "WHERE s.id_Solicitud = ?1")
	public List<Verificacion> verificacionxSolicitud(Long idSolicitud);
	
	 @Query("SELECT v FROM Verificacion v WHERE v.solicitud.id_Solicitud = :idSolicitud AND v.Nombre_verificacion = :nombre")
	    Optional<Verificacion> findBySolicitudAndNombre(@Param("idSolicitud") Long idSolicitud, @Param("nombre") String nombre);
	   
}
