package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Departamento;

@Repository
public interface DepartamentoDao extends JpaRepository<Departamento,Long>{

}
