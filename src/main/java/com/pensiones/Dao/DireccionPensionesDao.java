package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.DireccionPensiones;

@Repository
public interface DireccionPensionesDao extends JpaRepository<DireccionPensiones,Long>{

}
