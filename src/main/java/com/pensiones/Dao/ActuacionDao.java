package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Actuacion;

@Repository
public interface ActuacionDao extends JpaRepository<Actuacion,Long>{

}
