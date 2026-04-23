package com.pensiones.Controllers;

import java.util.List;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.DTO.RequerimientoDocumentalDTO;
import com.pensiones.Entity.RequerimientoDocumental;
import com.pensiones.Service.RequerimientoService;

@Controller
@RequestMapping
public class RequerimientosController {

	@Autowired
	private RequerimientoService requerimientoService;
	
	@PreAuthorize("hasAuthority('PANEL_REQUERIMIENTOS_OBP')")
	@GetMapping("/requerimientosobp")
	public String home(Model model) {
	
		
	return "boardrequerimientos";
	}
	@PreAuthorize("hasAuthority('LISTAR_REQUERIMIENTOS_OBP')")
	@GetMapping("/requerimientosobp/all")
	@ResponseBody
	public List<RequerimientoDocumentalDTO> listarTodo(){
		List<RequerimientoDocumental> requerimientos = requerimientoService.listRequerimientos();
		List<RequerimientoDocumentalDTO> request = new ArrayList<RequerimientoDocumentalDTO>();
		for (int i = 0;i<requerimientos.size();i++) {
			RequerimientoDocumental reqor = requerimientos.get(i);
			RequerimientoDocumentalDTO req = new RequerimientoDocumentalDTO();
			req.setEntregado(reqor.isEntregado());
			req.setFecha_requerimiento(String.valueOf(reqor.getFecha_requerimiento()));
			req.setIdPersona(reqor.getPersona().getId_Persona());
			req.setIdSolicitud(reqor.getSolicitud().getId_Solicitud());
			req.setNombre(reqor.getNombre());
			req.setNombrePersona(reqor.getPersona().getPrimerNombre()+" "+reqor.getPersona().getPrimerApellido());
			req.setNumeroDocumentopersona(reqor.getPersona().getNumeroDocumento());
			req.setObservacion("");
			req.setTipo_solicitud(reqor.getTipo_solicitud());
			req.setIdRequerimiento(reqor.getId_Requerimiento());
			request.add(req);
			
		}
		return request;
	}
	@PreAuthorize("hasAuthority('ACTUALIZAR_ENTREGA_REQUERIMIENTOS_OBP')")
	@PutMapping("/requerimientosobp/update-entregado/{id}")
	public ResponseEntity<String> actualizarEstado(
	        @PathVariable Long id,
	        @RequestParam boolean estado) {

	    RequerimientoDocumental req = requerimientoService.findOne(id);
	    req.setEntregado(estado);
	    req.setFecha_solucion(Timestamp.valueOf(LocalDateTime.now()));
	    requerimientoService.save(req);
	    return ResponseEntity.ok("Estado actualizado correctamente");
	}
	
	@PreAuthorize("hasAuthority('ACTUALIZAR_ENTREGA_REQUERIMIENTOS_OBP')")
	@DeleteMapping("/requerimientosobp/delete/{id}")
	public ResponseEntity<String> eliminarRequerimiento(@PathVariable Long id) {
	    requerimientoService.delete(id);
	    return ResponseEntity.ok("Requerimiento eliminado correctamente");
	}

}
