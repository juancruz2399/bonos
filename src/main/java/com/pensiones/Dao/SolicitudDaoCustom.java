package com.pensiones.Dao;

import java.sql.Date;
import java.util.List;

import com.pensiones.Entity.Solicitud;

public interface SolicitudDaoCustom {

	List<Object[]> contarSolicitudesNuevasPorPeriodo(
            Date inicio,
            Date fin,
            TipoAgrupacion tipo
    );

    List<Solicitud> obtenerSolicitudesNuevasDetalle(
            Date inicio,
            Date fin,
            Integer mes,
            Integer semana
    );
    
    List<Object[]> contarSolicitudesPorPeriodoYFiltro(
            Date inicio,
            Date fin,
            TipoAgrupacion tipoAgrupacion,
            TipoFiltro filtro
    );

    List<Solicitud> obtenerDetalle(
        Date inicio,
        Date fin,
        TipoFiltro filtro,
        Long idFiltro
    );
    Long obtenerIdPorLabel(TipoFiltro filtro, String label);
    
    public List<Object[]> obtenerDatosGraficoMensual(
	        TipoFiltro filtro,
	        Date fechaInicio,
	        Date fechaFin);
    
 
	public List<Object[]> obtenerResumenAgrupado(
	        TipoFiltro filtro,
	        Date fechaInicio,
	        Date fechaFin);
	
	public List<Object[]> obtenerDatosGrafico(
            TipoFiltro filtro,
            Date fechaInicio,
            Date fechaFin);
	
	public List<Object[]> obtenerGrafico(
            TipoFiltro filtro,
            Date inicio,
            Date fin);
	
	public Object[] obtenerResumen(Date inicio, Date fin);
    
}
