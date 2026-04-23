package com.pensiones.Controllers;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.DTO.PagoDTO;
import com.pensiones.Service.PagoService;
import com.pensiones.Service.SolicitudService;
import com.pensiones.Entity.Pago;
import com.pensiones.Entity.Solicitud;

@Controller
@RequestMapping
public class TerminacionController {
	
	@Autowired 
	private PagoService pagoService;
	
	@Autowired
	private SolicitudService solicitudService;
	
	@PreAuthorize("hasAuthority('PANEL_FINANCIERO')")
	@GetMapping("/boardcontabilidad")
	public String hometerminacion(Model model) {
	
	return "boardcontabilidad";
	}
	@PreAuthorize("hasAuthority('CREAR_PAGO')")
	@PostMapping("/api/pagos/crear")
    public ResponseEntity<Pago> crearPago(@RequestBody PagoDTO dto) {
        Pago pago = pagoService.crearPago(dto);
        return ResponseEntity.ok(pago);
    }
	@PreAuthorize("hasAuthority('LISTAR_PAGOS')")
	@GetMapping("/api/pagos")
	@ResponseBody
	public List<PagoDTO> listarPagos(){
		
		List<Pago> pagos = pagoService.listPagos();
		List<PagoDTO> dto = new ArrayList<PagoDTO>();
		for(int i = 0;i<pagos.size();i++) {
			PagoDTO p = new PagoDTO();
			Pago pago = pagos.get(i);
			p.setCedula(pago.getSolicitud().getPersona().getNumeroDocumento());
			p.setFechaPago(pago.getFecha_pago().toLocalDate());
			p.setIdPago(pago.getId_Pago());
			p.setIdProyeccion(pago.getProyeccion().getId_Proyeccion());
			p.setMedioPago(pago.getMedio_pago());
			p.setNombre(pago.getSolicitud().getPersona().getPrimerNombre()+" "+pago.getSolicitud().getPersona().getPrimerApellido());
			p.setNumeroResolucion(pago.getProyeccion().getNumero_resolucion());
			p.setValorPagado(pago.getValor());
			p.setVigencia(pago.getVigencia());
			dto.add(p);
			
		}
		return dto;
		
		
 	}
	
	@PreAuthorize("hasAuthority('PANEL_FINANCIERO')")
	@PutMapping("/solicitudes/{idSolicitud}/estado-final")
	public ResponseEntity<?> cambiarEstadoFinal(
	        @PathVariable Long idSolicitud,
	        @RequestParam String estadoFinal) {

	    Solicitud solicitud = solicitudService.findOne(idSolicitud);
	    if (solicitud == null)
	        return ResponseEntity.notFound().build();

	    switch (estadoFinal.toUpperCase()) {

	        case "REDIMIDO":
	            solicitud.setRedimido(true);
	            solicitud.setAnulado(false);
	            solicitud.setEstado("REDIMIDO");
	            break;

	        case "EN REDENCION":
	            solicitud.setRedimido(false);
	            solicitud.setAnulado(false);
	            solicitud.setEstado("EN REDENCION");
	            break;

	        case "ANULADO":
	            solicitud.setAnulado(true);
	            solicitud.setRedimido(false);
	            solicitud.setEstado("ANULADO");
	            break;

	        default:
	            return ResponseEntity.badRequest()
	                    .body("Estado no reconocido: " + estadoFinal +
	                          ". Valores válidos: REDIMIDO, EN REDENCION, ANULADO");
	    }

	    solicitudService.save(solicitud);
	    return ResponseEntity.ok("Estado actualizado a: " + estadoFinal);
	}
	

}
