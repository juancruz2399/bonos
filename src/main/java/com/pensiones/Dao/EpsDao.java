package com.pensiones.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Eps;

@Repository
public interface EpsDao extends JpaRepository<Eps,Long>{

}
