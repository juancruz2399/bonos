package com.pensiones.Dao;

import com.pensiones.Entity.Proyeccion;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Entity.Verificacion;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudDao extends JpaRepository<Solicitud,Long>, SolicitudDaoCustom{


	@Query("SELECT s FROM Solicitud s "
			+ "WHERE s.usuario IS NULL")
	public List<Solicitud> solicitudesSinUsuario();
	
	@Query("""
		    SELECT s FROM Solicitud s
		    WHERE s.usuario IS NOT NULL
		    AND s.Fecha_radicacion = (
		        SELECT MAX(s2.Fecha_radicacion)
		        FROM Solicitud s2
		        WHERE s2.persona = s.persona
		    )
		""")
		List<Solicitud> solicitudesConUsuario();
	
	@Query(value = "SELECT * FROM solicitud s "
	        + "INNER JOIN persona p ON s.id_persona_fk = p.id_persona "
	        + "WHERE p.id_persona = ?1 "
	        + "ORDER BY s.id_solicitud LIMIT 1", nativeQuery = true)
	public Solicitud ultimaSolicitudPersona(Long idPersona);

	@Query("""
	        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
	        FROM Solicitud s
	        JOIN s.persona p
	        JOIN s.afp a
	        WHERE p.NumeroDocumento = :cedula
	          AND UPPER(a.Nombre) = UPPER(:afp)
	          AND s.Fecha_radicacion = :fecha
	          AND s.Valor_actualizacion = :valor
	          AND s.Quyne = :quyne
	    """)
	  public boolean existeSolicitudDuplicada(
	        @Param("cedula") String cedula,
	        @Param("afp") String afp,
	        @Param("fecha") Date fecha,
	        @Param("valor") double valor,
	        @Param("quyne") String quyne
	    );
	
	@Query(value = "SELECT " +
            "s.quyne AS quyne, " +
            "s.fecha_radicacion AS fechaRadicacion, " +
            "s.fecha_recibido AS fechaRecibido, " +
            "s.fecha_asignacion_archivo AS fechaAsignacionArchivo, " +
            "s.fecha_asignacion_personal AS fechaAsignacionPersonal, " +
            "s.fecha_vencimiento AS fechaVencimiento, " +
            "s.fecha_ultima_actualizacion AS fechaActualizacion, " +
            "s.folios AS folios, " +
            "s.nuevo AS nuevo, " +
            "s.asunto AS asunto, " +
            "s.estado AS estado, " +
            "u.nombre AS usuario, " +
            "r.nombre AS responsableReparto, " +
            "p.nombre AS prestacion " +
            "FROM solicitud s " +
            "LEFT JOIN usuario u ON s.id_usuario_fk = u.id_usuario " +
            "LEFT JOIN usuario r ON s.id_responsable_fk = r.id_usuario " +
            "LEFT JOIN prestacion p ON s.id_prestacion_fk = p.id_prestacion " +
            "WHERE s.fecha_radicacion BETWEEN :inicio AND :fin",
            nativeQuery = true)
    List<Object[]> findRadicadosBetween(@Param("inicio") LocalDate inicio,
                                        @Param("fin") LocalDate fin);
    
    @Query("""
    	       SELECT s 
    	       FROM Solicitud s
    	       LEFT JOIN s.verificaciones v
    	       WHERE v.id_Verificacion IS NULL
    	       AND s.Anulado = false
    	       AND s.Fecha_radicacion <= :fechaLimite
    	       """)
    public	List<Solicitud> findSolicitudesSinVerificacion(LocalDate fechaLimite);
    
    @Query("""
    	    SELECT s 
    	    FROM Solicitud s
    	    WHERE s.usuario IS NULL
    	      AND s.responsablereparto IS NULL
    	""")
    	List<Solicitud> buscarDevoluciones();
    
    @Query("SELECT s FROM Solicitud s " +
    	       "JOIN FETCH s.persona p " +
    	       "LEFT JOIN FETCH s.usuario u " +
    	       "LEFT JOIN FETCH s.responsablereparto r " +
    	       "WHERE p.NumeroDocumento = :numeroDocumento " +
    	       "AND s.Anulado = false " +
    	       "ORDER BY s.Fecha_radicacion ASC")
    	List<Solicitud> findByPersonaNumeroDocumento(@Param("numeroDocumento") String numeroDocumento);

    
    
    // Query de solicitudes no terminadas — va aquí porque retorna Solicitud
    @Query("SELECT s FROM Solicitud s " +
    	       "WHERE s.Anulado = false " +
    	       "AND NOT EXISTS (" +
    	       "  SELECT p FROM Proyeccion p " +
    	       "  WHERE p.solicitud = s " +
    	       "  AND p.Terminado = true" +
    	       ")")
    	List<Solicitud> findSolicitudesNoTerminadas();

    // Solicitudes devueltas y no terminadas
    @Query("SELECT s FROM Solicitud s " +
           "WHERE s.Anulado = false " +
           "AND s.responsablereparto IS NULL " +
           "AND s.usuario IS NULL " +
           "AND NOT EXISTS (" +
           "  SELECT p FROM Proyeccion p " +
           "  WHERE p.solicitud = s " +
           "  AND p.Terminado = true" +
           ")")
    List<Solicitud> findSolicitudesDevueltasNoTerminadas();
    
    
    @Query("SELECT s FROM Solicitud s " +
            "JOIN s.persona p " +
            "WHERE s.Anulado = false " +
            "AND NOT EXISTS (" +
            "  SELECT pr FROM Proyeccion pr " +
            "  WHERE pr.solicitud = s AND pr.Terminado = true" +
            ") " +
            "AND (" +
            "  p.PrimerNombre    ILIKE CONCAT('%', :q, '%') OR " +
            "  p.PrimerApellido  ILIKE CONCAT('%', :q, '%') OR " +
            "  p.SegundoNombre   ILIKE CONCAT('%', :q, '%') OR " +
            "  p.NumeroDocumento ILIKE CONCAT('%', :q, '%')" +
            ") " +
            "ORDER BY s.Fecha_radicacion DESC")
    List<Solicitud> buscarActivasPorNombreOCedula(@Param("q") String q);
    
    
}
