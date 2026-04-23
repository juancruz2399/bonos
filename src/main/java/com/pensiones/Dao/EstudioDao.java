package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Estudio;

@Repository
public interface EstudioDao extends JpaRepository<Estudio,Long>{

}
