package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Alerta;


@Repository
public interface AlertaDao extends JpaRepository<Alerta,Long>{


	@Query(value = """
	        SELECT 
	            a.id_alerta,
	            a.nombre,
	            a.mensaje,
	            a.tipo,
	            a.atendida,
	            a.fecha_generada,
	            a.id_solicitud_fk
	        FROM alerta a
	        WHERE a.atendida = false
	        ORDER BY a.fecha_generada DESC
	        """,
	        nativeQuery = true)
	  public  List<Object[]> obtenerAlertasPendientes();

    Long countByAtendidaFalse();
}
