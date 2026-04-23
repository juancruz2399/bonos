package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Repuesta;
@Repository
public interface RespuestaDao extends JpaRepository<Repuesta, Long> {

	@Query("SELECT r FROM Repuesta r "
	        + "INNER JOIN r.solicitud s "
	        + "WHERE s.id_Solicitud = ?1")
	public List<Repuesta> respuestaxSolicitud(Long idSolicitud);

}
