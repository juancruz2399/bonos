package com.pensiones.Dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Usuario;

@Repository
public interface UsuarioDao extends JpaRepository<Usuario, Long> {

    // Sin cambios — ya compatible
    @Query("SELECT u FROM Usuario u WHERE UPPER(u.Nombre) = UPPER(:nombre) AND UPPER(u.Apellido) = UPPER(:apellido)")
    public Optional<Usuario> buscarPorNombreApellido(
        @Param("nombre") String nombre,
        @Param("apellido") String apellido
    );

    // Sin cambios — ya compatible
    @Query("SELECT u FROM Usuario u WHERE u.Cedula = :cedula")
    public Optional<Usuario> findByCedula(@Param("cedula") String cedula);

    // Fix — eliminados los __ que corrompían el JPQL
    @Query("SELECT COUNT(u) > 0 FROM Usuario u WHERE u.Cedula = :cedula")
    public boolean existsByCedula(@Param("cedula") String cedula);

}
