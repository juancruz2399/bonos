package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Pago;

@Repository
public interface PagoDao extends JpaRepository<Pago,Long>{
	
	@Query("SELECT p FROM Pago p "
	        + "INNER JOIN p.solicitud s "
	        + "WHERE s.id_Solicitud = ?1")
	public List<Pago> pagosxSolicitud(Long idSolicitud);

}
