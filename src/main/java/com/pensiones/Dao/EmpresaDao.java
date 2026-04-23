package com.pensiones.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Empresa;
import com.pensiones.Entity.Verificacion;

@Repository
public interface EmpresaDao extends JpaRepository<Empresa,Long>{

	@Query("SELECT e FROM Empresa e "
			+ "WHERE e.Nombre_empresa=?1")
	public Empresa empresaxNombre(String nombre);

}
