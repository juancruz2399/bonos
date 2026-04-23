package com.pensiones.Controllers;

import java.util.List;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.DTO.RadicadoDTO;
import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.DTO.UsuarioDTO;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Entity.Usuario;
import com.pensiones.Service.PersonaService;
import com.pensiones.Service.ProyeccionService;
import com.pensiones.Service.QuyneService;
import com.pensiones.Service.SolicitudService;
import com.pensiones.Service.UsuarioService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping
public class RepartoController {

	
	@Autowired
	private PersonaService personaService;
	
	@Autowired
	private SolicitudService solicitudService;
	
	@Autowired
	private QuyneService quyneService;
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private ProyeccionService proyeccionService;
	
	@PreAuthorize("hasAuthority('PANEL_SOLICITUDES')")
	@GetMapping("/solicitudes")
	public String home(Model model) {
	
		
	return "boardsolicitudes";
	}
	@PreAuthorize("hasAuthority('LISTAR_SOLICITUDES_SIN_ASIGNAR')")
	@GetMapping("/solicitudes/listar")
	@ResponseBody
    public List<SolicitudDTO> listarSolicitudes() {
		
		List<Solicitud> solicitudes = solicitudService.solSinUser();
		List<SolicitudDTO> dtos = new ArrayList<SolicitudDTO>();
		for (Solicitud dto : solicitudes) {
		
			SolicitudDTO sol = new SolicitudDTO(dto);
			sol.setEstado(dto.getEstado());
			sol.setDetalle(dto.getObservaciones());
			sol.setFechaRadicacion(dto.getFecha_radicacion().toLocalDate());
			sol.setFechaRecibido(dto.getFecha_recibido().toLocalDate());
			sol.setFolios(dto.getFolios());
			sol.setIdAfp(dto.getAfp().getId_Afp());
			sol.setNombreAfp(dto.getAfp().getNombre());
			sol.setIdPersona(dto.getPersona().getId_Persona());
			sol.setNombrePersona(dto.getPersona().getPrimerNombre()+" "+dto.getPersona().getPrimerApellido());
			sol.setIdResponsable(dto.getResponsablereparto().getId_Usuario());
			sol.setNombreResponsable(dto.getResponsablereparto().getNombre()+" "+dto.getResponsablereparto().getApellido());
			sol.setNuevo(dto.isNuevo());
			sol.setObservaciones(dto.getObservaciones());
			sol.setPrestacion(dto.getPrestacion().getId_Prestacion());
			sol.setNombrePrestacion(dto.getPrestacion().getNombre());
			sol.setQuyne(dto.getQuyne());
			sol.setTipoSolicitud(dto.getTipo_solicitud());
			sol.setIdSolicitud(dto.getId_Solicitud());
			dtos.add(sol);
		}
        return  dtos;
    }
	@PreAuthorize("hasAuthority('ASIGNAR_SOLICITUD_USUARIO')")
	@PutMapping("/asignar/{idSolicitud}/{idUsuario}")
    public ResponseEntity<?> asignarResponsable(
            @PathVariable Long idSolicitud,
            @PathVariable Long idUsuario) {
		solicitudService.asignarUsuario(idSolicitud, idUsuario);
		
        return ResponseEntity.ok("Asignado correctamente");
    }
	
	@PreAuthorize("hasAuthority('ASIGNAR_SOLICITUD_USUARIO')")
	@GetMapping("/solicitudes/buscar-reasignar")
	@ResponseBody
	public List<SolicitudDTO> buscarParaReasignar(@RequestParam String q) {

	    // Mínimo 2 caracteres para no traer todo
	    if (q == null || q.trim().length() < 2)
	        return Collections.emptyList();

	    List<Solicitud> solicitudes = solicitudService.buscarActivasPorNombreOCedula(q.trim());
	    List<SolicitudDTO> dtos = new ArrayList<>();

	    for (Solicitud dto : solicitudes) {
	        SolicitudDTO sol = new SolicitudDTO(dto);
	        sol.setIdSolicitud(dto.getId_Solicitud());
	        sol.setEstado(dto.getEstado());
	        sol.setFechaRadicacion(dto.getFecha_radicacion().toLocalDate());
	        sol.setFolios(dto.getFolios());
	        sol.setQuyne(dto.getQuyne());
	        sol.setNombreAfp(dto.getAfp().getNombre());
	        sol.setNombrePrestacion(dto.getPrestacion().getNombre());
	        sol.setNombrePersona(dto.getPersona().getPrimerNombre()
	                + " " + dto.getPersona().getPrimerApellido());
	        sol.setNumeroDocumento(dto.getPersona().getNumeroDocumento());

	        if (dto.getResponsablereparto() != null) {
	            sol.setIdResponsable(dto.getResponsablereparto().getId_Usuario());
	            sol.setNombreResponsable(dto.getResponsablereparto().getNombre()
	                    + " " + dto.getResponsablereparto().getApellido());
	        } else {
	            sol.setIdResponsable(null);
	            sol.setNombreResponsable(null);
	        }
	        dtos.add(sol);
	    }
	    return dtos;
	}
	
	@PreAuthorize("hasAuthority('ASIGNAR_SOLICITUD_USUARIO')")
	@PutMapping("/reasignar/{idSolicitud}/{idUsuario}")
	public ResponseEntity<?> reasignarResponsable(
	        @PathVariable Long idSolicitud,
	        @PathVariable Long idUsuario) {

	    Solicitud sol = solicitudService.findOne(idSolicitud);
	    if (sol == null)
	        return ResponseEntity.notFound().build();

	    // Si proyeccion.Terminado = true → la solicitud está terminada → no se reasigna
	    if (proyeccionService.solicitudEstaTerminada(idSolicitud))
	        return ResponseEntity.status(HttpStatus.CONFLICT)
	                .body("La solicitud ya está terminada y no puede reasignarse.");

	    Usuario nuevoResponsable = usuarioService.findOne(idUsuario);
	    if (nuevoResponsable == null)
	        return ResponseEntity.badRequest().body("Usuario no encontrado");

	    sol.setResponsablereparto(nuevoResponsable);
	    if (sol.getUsuario() == null) sol.setUsuario(nuevoResponsable);
	    solicitudService.save(sol);

	    return ResponseEntity.ok("Reasignado correctamente");
	}
	
	
	
	@PreAuthorize("hasAuthority('LISTAR_USUARIOS')")
	@GetMapping("/usuarios/listar")
	@ResponseBody
    public List<UsuarioDTO> listarUsuarios() {
		
		List<Usuario> usuarios = usuarioService.listUsuarios();
		List<UsuarioDTO> dtos = new ArrayList<UsuarioDTO>();
		for(int i = 0;usuarios.size()>i;i++) {
			UsuarioDTO user = new UsuarioDTO();
			Usuario u = usuarios.get(i);
			user.setCedula(u.getCedula());
			user.setIdUsuario(u.getId_Usuario());
			user.setNombre(u.getNombre()+" "+u.getApellido());
			dtos.add(user);
		}
		
		return dtos;
	}
	
	
	@GetMapping("/radicados/buscar")
    @ResponseBody
    public List<RadicadoDTO> buscarRadicados(@RequestParam("inicio") @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate inicio,
                                             @RequestParam("fin") @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate fin) {
        return quyneService.obtenerRadicados(inicio, fin);
    }

  
	
	
	
}
