package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Prestacion;

@Repository
public interface PrestacionDao extends JpaRepository<Prestacion,Long>{

	
}
