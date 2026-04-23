package com.pensiones.Dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Quyne;

@Repository
public interface QuyneDao extends JpaRepository<Quyne,Long>{

	@Query("SELECT q FROM Quyne q "
	        + "INNER JOIN q.solicitud s "
	        + "WHERE s.id_Solicitud = ?1")
	public List<Quyne> quynexSolicitud(Long idSolicitud);
	

	@Query(value = "SELECT " +
            "q.quyne AS quyne, " +
            "q.fecha_radicacion AS fechaRadicacion, " +
            "q.fecha_recibido AS fechaRecibido, " +
            "q.fecha_asignacion_archivo AS fechaAsignacionArchivo, " +
            "q.fecha_asignacion_personal AS fechaAsignacionPersonal, " +
            "q.fecha_vencimiento AS fechaVencimiento, " +
            "q.fecha_actualizacion AS fechaActualizacion, " +
            "q.folios AS folios, " +
            "q.nuevo AS nuevo, " +
            "q.asunto AS asunto, " +
            "q.estado AS estado, " +
            "u.nombre AS usuario, " +
            "r.nombre AS responsableReparto, " +
            "p.nombre AS prestacion " +
            "FROM quyne q " +
            "LEFT JOIN usuario u ON q.id_usuario_fk = u.id_usuario " +
            "LEFT JOIN usuario r ON q.id_responsable_fk = r.id_usuario " +
            "LEFT JOIN prestacion p ON q.id_prestacion_fk = p.id_prestacion " +
            "WHERE q.fecha_radicacion BETWEEN :inicio AND :fin",
            nativeQuery = true)
    List<Object[]> findRadicadosBetween(@Param("inicio") LocalDate inicio,
                                        @Param("fin") LocalDate fin);
}
