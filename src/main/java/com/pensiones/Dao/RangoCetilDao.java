package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.RangoCetil;

@Repository
public interface RangoCetilDao extends JpaRepository<RangoCetil,Long>{

	
	@Query("SELECT rc FROM RangoCetil rc "
	        + "INNER JOIN rc.cetil c "
	        + "WHERE c.id_Cetil = ?1")
	public List<RangoCetil> rangosxCetil(Long idCetil);

}
