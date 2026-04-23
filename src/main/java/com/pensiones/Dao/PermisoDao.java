package com.pensiones.Dao;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Permiso;


@Repository
public interface PermisoDao extends CrudRepository<Permiso, Long>{

	@Query("SELECT p FROM Permiso p WHERE p.idPermiso IN :ids")
    public Set<Permiso> findByIds(@Param("ids") List<Long> ids);

	@Query("SELECT p FROM Permiso p WHERE p.Codigo = :codigo")
    public Optional<Permiso> buscarPorCodigo(@Param("codigo") String codigo);

    @Query("SELECT p FROM Permiso p WHERE p.Estado = true")
    public List<Permiso> listarActivos();

}

