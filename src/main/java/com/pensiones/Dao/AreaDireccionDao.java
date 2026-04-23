package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.AreaDireccion;

@Repository
public interface AreaDireccionDao extends JpaRepository<AreaDireccion,Long>{

}
