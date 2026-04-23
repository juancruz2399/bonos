package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Autoridad;

@Repository
public interface AutoridadDao extends JpaRepository<Autoridad,Long>{

	
}
