package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.RequerimientoDocumental;
@Repository
public interface RequerimientoDao extends JpaRepository<RequerimientoDocumental, Long> {

	@Query("SELECT rd FROM RequerimientoDocumental rd "
	        + "INNER JOIN rd.solicitud s "
	        + "WHERE s.id_Solicitud = ?1")
	public List<RequerimientoDocumental> requerimientoxSolicitud(Long idSolicitud);

}
