package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Cetil;

@Repository
public interface CetilDao extends JpaRepository<Cetil,Long>{

	@Query("SELECT c FROM Cetil c "
			+ "INNER JOIN Verificacion v "
			+ "ON c.verificacion.id_Verificacion = v.id_Verificacion "
			+ "WHERE v.id_Verificacion=?1 "
			+ "ORDER BY c.id_Cetil DESC LIMIT 1")
	public Cetil ultimaCetilVerificacion(Long idVerificacion);
	
	@Query("SELECT c FROM Cetil c "
			+ "INNER JOIN Solicitud s "
			+ "ON s.id_Solicitud = c.solicitud.id_Solicitud "
			+ "WHERE s.id_Solicitud =?1 ")
	public List<Cetil> cetilxSolicitud(Long idSolicitud);
}
