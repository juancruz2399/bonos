package com.pensiones.Dao;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pensiones.Entity.Solicitud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@Repository
public class SolicitudDaoCustomImpl implements SolicitudDaoCustom{

	@PersistenceContext
    private EntityManager em;

	
	@Override
	public List<Object[]> contarSolicitudesNuevasPorPeriodo(
	        Date inicio, Date fin, TipoAgrupacion tipo) {

	    String selectPeriodo;
	    String groupBy;

	    if (tipo == TipoAgrupacion.SEMANA) {
	        selectPeriodo = "EXTRACT(ISOYEAR FROM fecha_radicacion), EXTRACT(WEEK FROM fecha_radicacion)";
	        groupBy       = "EXTRACT(ISOYEAR FROM fecha_radicacion), EXTRACT(WEEK FROM fecha_radicacion)";
	    } else {
	        selectPeriodo = "EXTRACT(YEAR FROM fecha_radicacion), EXTRACT(MONTH FROM fecha_radicacion)";
	        groupBy       = "EXTRACT(YEAR FROM fecha_radicacion), EXTRACT(MONTH FROM fecha_radicacion)";
	    }

	    String sql = """
	        SELECT %s, COUNT(*)
	        FROM solicitud
	        WHERE nuevo = true
	          AND fecha_radicacion BETWEEN :inicio AND :fin
	        GROUP BY %s
	        ORDER BY %s
	    """.formatted(selectPeriodo, groupBy, groupBy);

	    Query query = em.createNativeQuery(sql);
	    query.setParameter("inicio", inicio);
	    query.setParameter("fin", fin);

	    return query.getResultList();
	}

	@Override
	public List<Solicitud> obtenerSolicitudesNuevasDetalle(
	        Date inicio, Date fin, Integer mes, Integer semana) {

	    StringBuilder sql = new StringBuilder("""
	        SELECT * FROM solicitud s
	        WHERE s.nuevo = true
	          AND s.fecha_radicacion BETWEEN :inicio AND :fin
	    """);

	    if (mes != null) {
	        sql.append(" AND EXTRACT(MONTH FROM s.fecha_radicacion) = :mes");
	    }

	    sql.append(" ORDER BY s.fecha_radicacion DESC");

	    var query = em.createNativeQuery(sql.toString(), Solicitud.class);

	    query.setParameter("inicio", inicio);
	    query.setParameter("fin", fin);

	    if (mes != null) {
	        query.setParameter("mes", mes);
	    }

	    return query.getResultList();
	}
	
	@Override
	public List<Object[]> contarSolicitudesPorPeriodoYFiltro(
	        Date inicio, Date fin,
	        TipoAgrupacion tipoAgrupacion, TipoFiltro filtro) {

	    String periodoSelect;
	    String periodoGroup;

	    if (tipoAgrupacion == TipoAgrupacion.SEMANA) {
	        periodoSelect = "EXTRACT(ISOYEAR FROM s.fecha_radicacion), EXTRACT(WEEK FROM s.fecha_radicacion)";
	        periodoGroup  = periodoSelect;
	    } else {
	        periodoSelect = "EXTRACT(YEAR FROM s.fecha_radicacion), EXTRACT(MONTH FROM s.fecha_radicacion)";
	        periodoGroup  = periodoSelect;
	    }

	    String filtroSelect, filtroJoin, filtroGroup;

	    switch (filtro) {
	        case USUARIO:
	            filtroSelect = "u.nombre";
	            filtroJoin   = "JOIN usuario u ON s.id_usuario_fk = u.id_usuario";
	            filtroGroup  = "u.nombre";
	            break;
	        case PRESTACION:
	            filtroSelect = "p.nombre";
	            filtroJoin   = "JOIN prestacion p ON s.id_prestacion_fk = p.id_prestacion";
	            filtroGroup  = "p.nombre";
	            break;
	        case AFP:
	            filtroSelect = "a.nombre";
	            filtroJoin   = "JOIN afp a ON s.id_afp_fk = a.id_afp";
	            filtroGroup  = "a.nombre";
	            break;
	        default:
	            throw new IllegalArgumentException("Filtro no soportado");
	    }

	    String sql = """
	        SELECT %s, %s, COUNT(*)
	        FROM solicitud s
	        %s
	        WHERE s.nuevo = true
	          AND s.fecha_radicacion BETWEEN :inicio AND :fin
	        GROUP BY %s, %s
	        ORDER BY %s, %s
	    """.formatted(
	        periodoSelect, filtroSelect, filtroJoin,
	        periodoGroup, filtroGroup,
	        periodoGroup, filtroGroup
	    );

	    Query query = em.createNativeQuery(sql);
	    query.setParameter("inicio", inicio);
	    query.setParameter("fin", fin);

	    return query.getResultList();
	}

	
	@Override
	public List<Solicitud> obtenerDetalle(
	        Date inicio,
	        Date fin,
	        TipoFiltro filtro,
	        Long idFiltro) {

	    StringBuilder jpql = new StringBuilder(
	        "SELECT s FROM Solicitud s " +
	        "WHERE s.Nuevo = true " +
	        "AND s.Fecha_radicacion BETWEEN :inicio AND :fin "
	    );

	    if (filtro == TipoFiltro.USUARIO) {
	        jpql.append("AND s.usuario.id = :id ");
	    }
	    else if (filtro == TipoFiltro.PRESTACION) {
	        jpql.append("AND s.prestacion.id = :id ");
	    }
	    else if (filtro == TipoFiltro.AFP) {
	        jpql.append("AND s.afp.id = :id ");
	    }

	    jpql.append("ORDER BY s.Fecha_radicacion DESC");

	    TypedQuery<Solicitud> q =
	        em.createQuery(jpql.toString(), Solicitud.class);

	    q.setParameter("inicio", inicio);
	    q.setParameter("fin", fin);
	    q.setParameter("id", idFiltro);

	    return q.getResultList();
	}

	
	@Override
    public Long obtenerIdPorLabel(TipoFiltro filtro, String label) {

        String sql;

        switch (filtro) {
            case USUARIO:
                sql = "SELECT id_usuario FROM usuario WHERE nombre = :label";
                break;
            case PRESTACION:
                sql = "SELECT id_prestacion FROM prestacion WHERE nombre = :label";
                break;
            case AFP:
                sql = "SELECT id_afp FROM afp WHERE nombre = :label";
                break;
            default:
                throw new IllegalArgumentException("Filtro no soportado");
        }

        return ((Number) em.createNativeQuery(sql)
            .setParameter("label", label)
            .getSingleResult())
            .longValue();
    }
	
	@Override
	public List<Object[]> obtenerDatosGraficoMensual(
	        TipoFiltro filtro, Date fechaInicio, Date fechaFin) {

	    String selectExtra = "", join = "", groupExtra = "";

	    switch (filtro) {
	        case USUARIO:
	            selectExtra = ", COALESCE(u.nombre,'SIN DATO')";
	            join        = " JOIN usuario u ON u.id_usuario = s.id_usuario_fk ";
	            groupExtra  = ", u.nombre";
	            break;
	        case PRESTACION:
	            selectExtra = ", COALESCE(p.nombre,'SIN DATO')";
	            join        = " JOIN prestacion p ON p.id_prestacion = s.id_prestacion_fk ";
	            groupExtra  = ", p.nombre";
	            break;
	        case AFP:
	            selectExtra = ", COALESCE(a.nombre,'SIN DATO')";
	            join        = " JOIN afp a ON a.id_afp = s.id_afp_fk ";
	            groupExtra  = ", a.nombre";
	            break;
	    }

	    StringBuilder sql = new StringBuilder();
	    sql.append("SELECT ");
	    sql.append("EXTRACT(YEAR FROM s.fecha_radicacion) AS anio, ");  // YEAR() → EXTRACT
	    sql.append("EXTRACT(MONTH FROM s.fecha_radicacion) AS mes ");   // MONTH() → EXTRACT
	    sql.append(selectExtra);
	    sql.append(", COUNT(*) AS total ");
	    sql.append("FROM solicitud s ");
	    sql.append(join);
	    sql.append("WHERE s.fecha_radicacion BETWEEN :inicio AND :fin ");
	    sql.append("GROUP BY anio, mes ");
	    sql.append(groupExtra);
	    sql.append(" ORDER BY anio, mes");

	    return em.createNativeQuery(sql.toString())
	            .setParameter("inicio", fechaInicio)
	            .setParameter("fin", fechaFin)
	            .getResultList();
	}
	
	@Override
	public List<Object[]> obtenerResumenAgrupado(
	        TipoFiltro filtro, Date fechaInicio, Date fechaFin) {

	    String selectExtra = "", join = "", groupExtra = "";

	    switch (filtro) {
	        case USUARIO:
	            selectExtra = ", COALESCE(u.nombre,'SIN DATO') AS etiqueta";
	            join        = " LEFT JOIN usuario u ON u.id_usuario = s.id_usuario_fk ";
	            groupExtra  = ", etiqueta";
	            break;
	        case PRESTACION:
	            selectExtra = ", COALESCE(p.nombre,'SIN DATO') AS etiqueta";
	            join        = " LEFT JOIN prestacion p ON p.id_prestacion = s.id_prestacion_fk ";
	            groupExtra  = ", etiqueta";
	            break;
	        case AFP:
	            selectExtra = ", COALESCE(a.nombre,'SIN DATO') AS etiqueta";
	            join        = " LEFT JOIN afp a ON a.id_afp = s.id_afp_fk ";
	            groupExtra  = ", etiqueta";
	            break;
	    }

	    StringBuilder sql = new StringBuilder();
	    sql.append("SELECT ");
	    sql.append(selectExtra.substring(2));
	    sql.append(", COUNT(*) AS radicadas ");
	    sql.append(", SUM(CASE WHEN s.id_usuario_fk IS NOT NULL THEN 1 ELSE 0 END) AS asignadas ");
	    sql.append(", SUM(CASE WHEN s.proyeccion_terminada = true THEN 1 ELSE 0 END) AS resueltas ");  // 1 → true
	    sql.append(", SUM(CASE WHEN s.redimido = true THEN 1 ELSE 0 END) AS redimidas ");              // 1 → true
	    sql.append(", SUM(CASE WHEN s.anulado = true THEN 1 ELSE 0 END) AS anuladas ");               // 1 → true
	    sql.append("FROM solicitud s ");
	    sql.append(join);
	    sql.append("WHERE s.fecha_radicacion BETWEEN :inicio AND :fin ");
	    sql.append("GROUP BY ");
	    sql.append(groupExtra.substring(2));
	    sql.append(" ORDER BY radicadas DESC");

	    return em.createNativeQuery(sql.toString())
	            .setParameter("inicio", fechaInicio)
	            .setParameter("fin", fechaFin)
	            .getResultList();
	}
	
	@Override
	public List<Object[]> obtenerDatosGrafico(
	        TipoFiltro filtro, Date fechaInicio, Date fechaFin) {

	    String selectExtra = "", join = "", groupExtra = "";

	    switch (filtro) {
	        case USUARIO:
	            selectExtra = ", COALESCE(u.nombre,'SIN DATO')";
	            join        = " LEFT JOIN usuario u ON u.id_usuario = s.id_usuario_fk ";
	            groupExtra  = ", u.nombre";
	            break;
	        case PRESTACION:
	            selectExtra = ", COALESCE(p.nombre,'SIN DATO')";
	            join        = " LEFT JOIN prestacion p ON p.id_prestacion = s.id_prestacion_fk ";
	            groupExtra  = ", p.nombre";
	            break;
	        case AFP:
	            selectExtra = ", COALESCE(a.nombre,'SIN DATO')";
	            join        = " LEFT JOIN afp a ON a.id_afp = s.id_afp_fk ";
	            groupExtra  = ", a.nombre";
	            break;
	    }

	    StringBuilder sql = new StringBuilder();
	    sql.append("SELECT ");
	    sql.append("EXTRACT(YEAR FROM s.fecha_radicacion), ");   // YEAR() → EXTRACT
	    sql.append("EXTRACT(MONTH FROM s.fecha_radicacion) ");  // MONTH() → EXTRACT
	    sql.append(selectExtra);
	    sql.append(", COUNT(*) ");
	    sql.append("FROM solicitud s ");
	    sql.append(join);
	    sql.append("WHERE s.fecha_radicacion BETWEEN :inicio AND :fin ");
	    sql.append("GROUP BY EXTRACT(YEAR FROM s.fecha_radicacion), EXTRACT(MONTH FROM s.fecha_radicacion) ");
	    sql.append(groupExtra);
	    sql.append(" ORDER BY 1,2");

	    return em.createNativeQuery(sql.toString())
	            .setParameter("inicio", fechaInicio)
	            .setParameter("fin", fechaFin)
	            .getResultList();
	}

 // ================================
    // RESUMEN
    // ================================
	public Object[] obtenerResumen(Date inicio, Date fin) {

	    String sql =
	        "SELECT " +
	        "SUM(s.valor_actualizacion), " +
	        "SUM(s.valor_capitalizacion), " +
	        "AVG(s.valor_actualizacion), " +
	        "SUM(CASE WHEN (s.valor_actualizacion)>0 THEN 1 ELSE 0 END) " +
	        "FROM solicitud s " +
	        "WHERE s.fecha_radicacion BETWEEN :i AND :f";

	    return (Object[]) em.createNativeQuery(sql)
	            .setParameter("i", inicio)
	            .setParameter("f", fin)
	            .getSingleResult();
	}



    // ================================
    // GRAFICO
    // ================================

public List<Object[]> obtenerGrafico(
        TipoFiltro filtro, Date inicio, Date fin) {

    String selectExtra = "", join = "", groupExtra = "";

    switch (filtro) {
        case USUARIO:
            selectExtra = ", COALESCE(u.nombre,'SIN DATO')";
            join        = " LEFT JOIN usuario u ON u.id_usuario=s.id_usuario_fk ";
            groupExtra  = ", u.nombre";
            break;
        case PRESTACION:
            selectExtra = ", COALESCE(p.nombre,'SIN DATO')";
            join        = " LEFT JOIN prestacion p ON p.id_prestacion=s.id_prestacion_fk ";
            groupExtra  = ", p.nombre";
            break;
        case AFP:
            selectExtra = ", COALESCE(a.nombre,'SIN DATO')";
            join        = " LEFT JOIN afp a ON a.id_afp=s.id_afp_fk ";
            groupExtra  = ", a.nombre";
            break;
    }

    StringBuilder sql = new StringBuilder();
    sql.append("SELECT ");
    sql.append("COALESCE(");
    sql.append("CASE WHEN 1=1 THEN ");
    sql.append(selectExtra.substring(2));
    sql.append(" END,'SIN DATO'), ");
    sql.append("SUM(s.valor_actualizacion), ");
    sql.append("SUM(CASE WHEN s.proyeccion_terminada = false ");  // =0 → false
    sql.append("THEN (s.valor_actualizacion) ");
    sql.append("ELSE 0 END) ");
    sql.append("FROM solicitud s ");
    sql.append(join);
    sql.append("WHERE s.fecha_radicacion BETWEEN :i AND :f ");
    sql.append("GROUP BY 1 ");
    sql.append("ORDER BY 1");

    return em.createNativeQuery(sql.toString())
            .setParameter("i", inicio)
            .setParameter("f", fin)
            .getResultList();
}








}