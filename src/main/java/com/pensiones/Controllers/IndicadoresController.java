package com.pensiones.Controllers;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.DTO.EconomicoGraficoDto;
import com.pensiones.DTO.EconomicoResumenDto;
import com.pensiones.DTO.GraficoMensualDto;
import com.pensiones.DTO.ResumenDto;
import com.pensiones.DTO.ResumenSolicitudDTO;
import com.pensiones.DTO.SolcitudDetalleDTO;
import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.Dao.TipoAgrupacion;
import com.pensiones.Dao.TipoFiltro;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Service.SolicitudService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping
public class IndicadoresController {
	
	@Autowired
	private SolicitudService solicitudService;

	@PreAuthorize("hasAuthority('PANEL_INDICADORES')")
	@GetMapping("/boardindicadores")
	public String indicadores(Model model) {
	
		
	return "boardindicadores";
	}
	
	@PreAuthorize("hasAuthority('INFORME_SOLICITUDES_NUEVAS')")
	@GetMapping("/nuevas/resumen")
	@ResponseBody
    public List<Object[]> resumenSolicitudesNuevas(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin,
            @RequestParam TipoAgrupacion tipo) {
    
    	
        return solicitudService.contarSolicitudesNuevasPorPeriodo(
                Date.valueOf(inicio), Date.valueOf(fin), tipo);
    }

    // 🔹 DETALLE (click en gráfica → modal)
    @PreAuthorize("hasAuthority('INFORME_SOLICITUDES_NUEVAS_DETALLE')")
    @GetMapping("/nuevas/detalle")
    @ResponseBody
    public List<SolicitudDTO> detalleSolicitudesNuevas(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin,
            @RequestParam(required = false) Integer mes,
            @RequestParam(required = false) Integer semana) {

        return solicitudService.obtenerSolicitudesNuevasDetalle(
        		Date.valueOf(inicio), Date.valueOf(fin), mes, semana);
    }
    /*
    @GetMapping("/solicitudes/resumen")
    @ResponseBody
    public List<ResumenSolicitudDTO> resumen(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            @RequestParam TipoFiltro filtro
    ) {
        return solicitudService.obtenerResumen(inicio, fin, filtro);
    }
    */

    /* ===============================
       DETALLE PARA MODAL
    ================================ */
    @PreAuthorize("hasAuthority('INFORME_SOLICITUDES_NUEVAS_DETALLE')")
    @GetMapping("/solicitudes/detalle")
    @ResponseBody
    public List<SolcitudDetalleDTO> detalle(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            @RequestParam TipoFiltro filtro,
            @RequestParam String label
    ) {
        return solicitudService.obtenerDetalle(inicio, fin, filtro, label);
    }

    /* ===============================
       EXPORTAR A EXCEL
    ================================ */
    @PreAuthorize("hasAuthority('EXPORTAR_EXCEL_SOLICITUDES_NUEVAS')")
    @GetMapping("/solicitudes/exportar")
    @ResponseBody
    public void exportarExcel(
            @RequestParam("inicio")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate inicio,

            @RequestParam("fin")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fin,

            @RequestParam("filtro")
            TipoFiltro filtro,

            jakarta.servlet.http.HttpServletResponse response
    ) {

        response.setContentType(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );

        response.setHeader(
            "Content-Disposition",
            "attachment; filename=solicitudes.xlsx"
        );

        try {
            solicitudService.exportarExcel(
                inicio,
                fin,
                filtro,
                response.getOutputStream()
            );
        } catch (Exception e) {
            throw new RuntimeException("Error exportando Excel", e);
        }
    }
    
    @GetMapping("/grafico-mensual")
    @ResponseBody
    public List<GraficoMensualDto> graficoMensual(
            @RequestParam TipoFiltro filtro,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate inicio,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fin
    ) {

        return solicitudService.obtenerDatosMensuales(filtro, Date.valueOf(inicio), Date.valueOf(fin));
    }
    
    @GetMapping("/dashboard/resumen")
    @ResponseBody
    public List<ResumenDto> obtenerResumen(
            @RequestParam TipoFiltro filtro,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fin
    ) {

        return solicitudService.obtenerResumenAgrupado(
                filtro,
                Date.valueOf(inicio),
                Date.valueOf(fin)
        );
    }
    @GetMapping("/dashboard/grafico")
    @ResponseBody
    public List<Object[]> obtenerGrafico(
            @RequestParam TipoFiltro filtro,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fin
    ) {

        return solicitudService.obtenerDatosGrafico(
                filtro,
                Date.valueOf(inicio),
                Date.valueOf(fin)
        );
    }
    
    @GetMapping("/economico/resumen")
    @ResponseBody
    public EconomicoResumenDto resumen(
            @RequestParam TipoFiltro filtro,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate fin){

        return solicitudService.resumen(Date.valueOf(inicio),Date.valueOf(fin));
    }


    @GetMapping("/economico/grafico")
    @ResponseBody
    public List<EconomicoGraficoDto> grafico(
            @RequestParam TipoFiltro filtro,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate fin){

        return solicitudService.grafico(filtro,Date.valueOf(inicio),Date.valueOf(fin));
    }
    
    

    
	
}
