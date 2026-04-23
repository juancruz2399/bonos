package com.pensiones.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Afp;

@Repository
public interface AfpDao extends JpaRepository<Afp,Long>{

	@Query("SELECT a FROM Afp a WHERE UPPER(a.Nombre) = UPPER(:nombre)")
	public Optional<Afp> buscarPorNombre(@Param("nombre") String nombre);

	@Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Afp a WHERE UPPER(a.Nombre) = UPPER(:nombre)")
	boolean existePorNombre(@Param("nombre") String nombre);

	@Query("SELECT a FROM Afp a WHERE a.Nombre ILIKE CONCAT('%', :q, '%')")
	List<Afp> buscarPorNombreLista(@Param("q") String q);
    
	
}
