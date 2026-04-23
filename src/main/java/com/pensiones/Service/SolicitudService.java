package com.pensiones.Service;

import java.io.OutputStream;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import com.pensiones.DTO.EconomicoGraficoDto;
import com.pensiones.DTO.EconomicoResumenDto;
import com.pensiones.DTO.GraficoMensualDto;
import com.pensiones.DTO.RadicadoDTO;
import com.pensiones.DTO.ResumenDto;
import com.pensiones.DTO.ResumenSolicitudDTO;
import com.pensiones.DTO.SolcitudDetalleDTO;
import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.Dao.TipoAgrupacion;
import com.pensiones.Dao.TipoFiltro;
import com.pensiones.Entity.Solicitud;


public interface SolicitudService {

	public List<Solicitud> listSolicitudes();
	public Solicitud findOne(Long id);
	public void save(Solicitud solicitud);
	public void delete(Long id);
	
	public List<Solicitud> solSinUser();
	public List<Solicitud> solConUser();
	public void asignarUsuario(Long idSolicitud,Long idUsuario);
	public Solicitud ultimaSolicitudPersona(Long idPersona);
	
	List<Object[]> contarSolicitudesNuevasPorPeriodo(
            Date inicio,
            Date fin,
            TipoAgrupacion tipo
    );

    List<SolicitudDTO> obtenerSolicitudesNuevasDetalle(
            Date inicio,
            Date fin,
            Integer mes,
            Integer semana
    );
    
    public List<ResumenSolicitudDTO> obtenerResumen(
            LocalDate inicio,
            LocalDate fin,
            TipoAgrupacion tipoAgrupacion,
            TipoFiltro filtro
    );
    public List<SolcitudDetalleDTO> obtenerDetalle(
            LocalDate inicio,
            LocalDate fin,
            TipoFiltro filtro,
            String label
    );
    public List<SolcitudDetalleDTO> obtenerDetalleParaExportar(
            LocalDate inicio,
            LocalDate fin,
            TipoFiltro filtro
    );
    public void exportarExcel(
            LocalDate inicio,
            LocalDate fin,
            TipoFiltro filtro,
            OutputStream outputStream
    ) ;
    public void importarSolicitudes(List<SolicitudDTO> filas);
    
    public List<GraficoMensualDto> obtenerDatosMensuales(
            TipoFiltro filtro,
            Date fechaInicio,
            Date fechaFin
    );
    
    public List<ResumenDto> obtenerResumenAgrupado(
            TipoFiltro filtro,
            Date inicio,
            Date fin);
    public List<Object[]> obtenerDatosGrafico(
            TipoFiltro filtro,
            Date inicio,
            Date fin
    );
    
    public EconomicoResumenDto resumen(Date i, Date f);
    
    public List<EconomicoGraficoDto> grafico(
            TipoFiltro filtro,
            Date i,
            Date f);
    
    public List<Solicitud> findSolicitudesVencidas(LocalDate fechaLimite);
    
    
    public List<SolicitudDTO> obtenerDevoluciones();
    
    public List<Solicitud> findByPersonaNumeroDocumento(String numeroDocumento);
    
    public List<Solicitud> findSolicitudesNoTerminadas();
    
    public List<Solicitud> buscarActivasPorNombreOCedula(String q);
    
    
    
    
    
}
