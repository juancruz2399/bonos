package com.pensiones.Controllers;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.DTO.ActuacionDTO;
import com.pensiones.DTO.CetilDTO;
import com.pensiones.DTO.HistorialDTO;
import com.pensiones.DTO.NegacionCetilDTO;
import com.pensiones.DTO.QuyneDTO;
import com.pensiones.DTO.ObjecionDTO;
import com.pensiones.DTO.RangocetilDTO;
import com.pensiones.DTO.RequerimientoDocumentalDTO;
import com.pensiones.DTO.RespuestaDTO;
import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.DTO.VerificacionDTO;
import com.pensiones.Entity.Persona;
import com.pensiones.Entity.Estudio;
import com.pensiones.Entity.Quyne;
import com.pensiones.Entity.Proyeccion;
import com.pensiones.Entity.Repuesta;
import com.pensiones.Entity.RequerimientoDocumental;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Entity.Actuacion;
import com.pensiones.Entity.Cetil;
import com.pensiones.Entity.Objecion;
import com.pensiones.Entity.RangoCetil;
import com.pensiones.Entity.Verificacion;
import com.pensiones.Service.ActuacionService;
import com.pensiones.Service.CetilService;
import com.pensiones.Service.EmpresaService;
import com.pensiones.Service.EstudioService;
import com.pensiones.Service.ObjecionService;
import com.pensiones.Service.PersonaService;
import com.pensiones.Service.ProyeccionService;
import com.pensiones.Service.QuyneService;
import com.pensiones.Service.RangoCetilService;
import com.pensiones.Service.RequerimientoService;
import com.pensiones.Service.RespuestaService;
import com.pensiones.Service.SolicitudService;
import com.pensiones.Service.VerificacionService;

import jakarta.persistence.EntityNotFoundException;

@Controller
@RequestMapping
public class EstudioController {
	
	@Autowired
	private ActuacionService actuacionService;

	@Autowired
	private SolicitudService solicitudService;
	
	@Autowired
	private VerificacionService verificacionService;
	
	@Autowired
	private PersonaService personaService;
	
	@Autowired
	private RequerimientoService requerimientoService;
	
	@Autowired
	private CetilService cetilService;
	
	@Autowired
	private EmpresaService empresaService;
	
	@Autowired
	private ObjecionService objecionService;
	
	@Autowired
	private QuyneService quyneService;
	
	@Autowired
	private RangoCetilService rangoService;
	
	@Autowired
	private RespuestaService respuestaService;
	
	@Autowired
	private EstudioService estudioService;
	
	@Autowired
	private ProyeccionService proyeccionService;
	

	@PreAuthorize("hasAuthority('PANEL_ESTUDIO')")
	@GetMapping("/boardestudio")
	public String home(Model model) {
		model.addAttribute("actuaciones", actuacionService.listActuaciones());
		
	
	return "boardestudio";
	}
	
	@PreAuthorize("hasAuthority('SOLICITUDES_ASIGNADAS')")
	@GetMapping("/solicitudesasignadas")
	@ResponseBody
    public List<SolicitudDTO> listarSolicitudes() {
		
		List<Solicitud> solicitudes = solicitudService.solConUser();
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
			sol.setTipoBono(dto.getAfp().getTipo_bono());
			sol.setCausal(dto.getCausal());
			sol.setConcurrencia(dto.getConcurrencia());
			dtos.add(sol);
		}
        return  dtos;
    }
	
	@PreAuthorize("hasAuthority('SOLICITUDES_ASIGNADAS')")
	@PostMapping("/solicitud/devolver-reparto/{idSolicitud}")
	@ResponseBody
	public ResponseEntity<?> devolverAReparto(
	        @PathVariable Long idSolicitud,
	        @RequestBody Map<String, String> body) {
	    try {
	        Solicitud s = solicitudService.findOne(idSolicitud);
	        if (s == null) return ResponseEntity.notFound().build();

	        String motivo = body.getOrDefault("motivo", "");

	        // Limpiar responsable y marcar para reparto
	        s.setResponsablereparto(null);
	        s.setUsuario(null);
	        s.setEstado("DEVUELTA A REPARTO");
	        s.setObservaciones("Devuelta: " + motivo);
	        s.setFecha_actualizacion(Timestamp.valueOf(LocalDateTime.now()));
	        solicitudService.save(s);

	        return ResponseEntity.ok("Solicitud devuelta a reparto correctamente");
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error: " + e.getMessage());
	    }
	}
	
	@PreAuthorize("hasAuthority('GUARDAR_VERIFICACIONES')")
	@PostMapping("/guardarverificaciones")
	public ResponseEntity<?> guardarVerificaciones(@RequestBody SolicitudDTO request) {
	    try {
	        Solicitud solicitud = solicitudService.findOne(request.getIdSolicitud());
	        solicitud.setCausal(request.getCausal());
	        solicitud.setConcurrencia(request.getConcurrencia());
	        solicitud.setObservaciones(request.getObservacion());

	        for (VerificacionDTO verificacionDTO : request.getVerificaciones()) {

	            // ✅ Buscar si ya existe una verificacion con ese nombre para esa solicitud
	            Optional<Verificacion> existente = verificacionService
	                .findBySolicitudAndNombre(request.getIdSolicitud(), verificacionDTO.getNombreVerificacion());

	            Verificacion verificacion = existente.orElse(new Verificacion());

	            // Actualizar o setear campos
	            verificacion.setCumple(verificacionDTO.isCumple());
	            verificacion.setNombre_verificacion(verificacionDTO.getNombreVerificacion());
	            verificacion.setObservacion(verificacionDTO.getObservacion());
	            verificacion.setSolicitud(solicitudService.findOne(verificacionDTO.getIdSolicitud()));
	            verificacion.setVisto(verificacionDTO.isVisto());
	            verificacion.setChecklist(true);

	            verificacionService.save(verificacion);
	        }

	        solicitudService.save(solicitud);
	        return ResponseEntity.ok("Verificaciones guardadas correctamente");

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body("Error al guardar la verificación: " + e.getMessage());
	    }
	}
	
	@PreAuthorize("hasAuthority('ELIMINAR_VERIFICACION')")
	@PostMapping("/eliminar-verificacion/{id}") 
	@ResponseBody
	public ResponseEntity<?> eliminarVerificacion(@PathVariable Long id) {
	    try {
	    	Verificacion v = verificacionService.findOne(id);
	    	v.setSolicitud(null);
	        verificacionService.delete(v.getId_Verificacion());
	        return ResponseEntity.ok("Verificación eliminada correctamente");
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body("Error al eliminar: " + e.getMessage());
	    }
	}
	
	@PreAuthorize("hasAuthority('VER_VERIFICACIONES')")
	@GetMapping("/verificaciones/{idSolicitud}")
	@ResponseBody
	public List<VerificacionDTO> obtenerVerificaciones(@PathVariable Long idSolicitud) {
        List<Verificacion> verificaciones = verificacionService.listVerificacionbySolicitud(idSolicitud);
        List<VerificacionDTO> dtos = new ArrayList<VerificacionDTO>();
        for(int i = 0;verificaciones.size()>i;i++) {
        	VerificacionDTO dto = new VerificacionDTO();
        	Verificacion v =  verificaciones.get(i);
        	dto.setChecklist(v.isChecklist());
        	dto.setConfirmacion(v.isConfirmacion());
        	dto.setCumple(v.isCumple());
        	if(dto.getFecha_final()!=null) {
        		dto.setFecha_final(v.getFecha_final().toLocalDate());
        	}
        	if(dto.getFecha_inicio()!=null) {
        		dto.setFecha_final(v.getFecha_final().toLocalDate());
        	}
        	if(dto.getFecha_radicacion()!=null) {
        		dto.setFecha_radicacion(v.getFecha_radicacion().toLocalDate());
        	}
        	if(dto.getFecha_verificacion()!=null) {
        		dto.setFecha_verificacion(v.getFecha_verificacion().toLocalDate());
        	}
        	dto.setIdSolicitud(v.getSolicitud().getId_Solicitud());
        	dto.setIdVerificacion(v.getId_Verificacion());
        	dto.setNombreVerificacion(v.getNombre_verificacion());
        	dto.setNumeroRadicado(v.getNumero_radicado());
        	dto.setObservacion(v.getObservacion());
        	dto.setVisto(v.isVisto());
        	if(dto.getFecha_ultima_actualizacion()!=null) {
        		dto.setFecha_ultima_actualizacion(v.getFecha_ultima_actualizacion().toLocalDate());
            	
        	}
        	dtos.add(dto);
        }
        return dtos;
    }
	@PreAuthorize("hasAuthority('BUSCAR_VERIFICACION')")
	@GetMapping("/buscar/verificacion/{idVerificacion}")
	@ResponseBody
	public VerificacionDTO obtenerVerificacionIndividual(@PathVariable Long idVerificacion) {
         
		Verificacion v = verificacionService.findOne(idVerificacion);
        VerificacionDTO dto = new VerificacionDTO();
        dto.setChecklist(true);
        if(v.getNumero_radicado()!=null) {
        	dto.setChecklist(false);
        }
        dto.setConfirmacion(v.isConfirmacion());
        dto.setCumple(v.isCumple());
        if(v.getFecha_radicacion()!=null) {
        	dto.setFecha_radicacion(v.getFecha_radicacion().toLocalDate());
            
        }
        if(v.getFecha_verificacion()!=null) {
        	dto.setFecha_verificacion(v.getFecha_verificacion().toLocalDate());
            
        }
        
         dto.setIdSolicitud(v.getSolicitud().getId_Solicitud());
        dto.setNombreVerificacion(v.getNombre_verificacion());
        dto.setNumeroRadicado(v.getNumero_radicado());
        dto.setObservacion(v.getObservacion());
        dto.setVisto(v.isVisto());
       
		return dto;
    }
	@PreAuthorize("hasAuthority('EDITAR_VERIFICACION')")
	@PutMapping("/verificaciones/editar")
	public ResponseEntity<?> actualizarVerificacion(
	       
	        @RequestBody VerificacionDTO dto
	) {
	    try {
	        Verificacion v = verificacionService.findOne(dto.getIdVerificacion());
	        v.setNombre_verificacion(dto.getNombreVerificacion());
	        v.setNumero_radicado(dto.getNumeroRadicado());
	        v.setFecha_radicacion(Date.valueOf(dto.getFecha_radicacion()));
	        v.setCumple(dto.isCumple());
	        verificacionService.save(v);
	    	return ResponseEntity.ok("Actualizado");
	    } catch (EntityNotFoundException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error interno");
	    }
	}

	
	@PreAuthorize("hasAuthority('VER_VERIFICACIONES')")
	@GetMapping("/solicitud/{id}")
	@ResponseBody
    public SolicitudDTO buscarSolicitud(@PathVariable Long id) {
		
		SolicitudDTO dto = new SolicitudDTO();
		Solicitud s = solicitudService.findOne(id);
		
		dto.setActuacion(s.getActuacion());
		dto.setAsunto(s.getAsunto());
		dto.setCausal(s.getCausal());
		dto.setConcurrencia(s.getConcurrencia());
		dto.setDetalle(s.getDetalle());
		dto.setEstado(s.getEstado());
		if(s.getFecha_radicacion()!=null) {
			dto.setFechaRadicacion(s.getFecha_radicacion().toLocalDate());
			
		}
		if(s.getFecha_recibido()!=null) {
			dto.setFechaRecibido(s.getFecha_recibido().toLocalDate());
			
		}
		if(s.getFecha_resolucion()!=null) {
			dto.setFechaResolucion(s.getFecha_resolucion().toLocalDate());
		}
		dto.setFolios(s.getFolios());
		dto.setIdAfp(s.getAfp().getId_Afp());
		dto.setIdPersona(s.getPersona().getId_Persona());
		dto.setIdResponsable(s.getResponsablereparto().getId_Usuario());
		dto.setIdSolicitud(s.getId_Solicitud());
		dto.setIdUsuario(s.getUsuario().getId_Usuario());
		dto.setNombreAfp(s.getAfp().getNombre());
		dto.setNombrePersona(s.getPersona().getPrimerNombre()+" "+s.getPersona().getPrimerApellido());
		dto.setNombrePrestacion(s.getPrestacion().getNombre());
		dto.setNombreResponsable(s.getResponsablereparto().getNombre()+" "+s.getResponsablereparto().getApellido());
		dto.setNombreUsuario(s.getUsuario().getNombre()+ " "+s.getUsuario().getApellido());
		dto.setNuevo(s.isNuevo());
		dto.setNumeroDocumento(s.getPersona().getNumeroDocumento());
		dto.setNumeroResolucion(s.getNumero_resolucion());
		dto.setObservacion(s.getObservaciones());
		dto.setPrestacion(s.getPrestacion().getId_Prestacion());
		dto.setQuyne(s.getQuyne());
		dto.setTipoBono("");
		dto.setTipoSolicitud(s.getTipo_solicitud());
		dto.setValorResolucion(s.getValor_capitalizacion());
		
		return dto;
	}
	@PreAuthorize("hasAuthority('REQUERIMIENTOS_OBP')")
	@PostMapping("/requerimientos")
	@ResponseBody
    public String crearRequerimientos(@RequestBody List<RequerimientoDocumentalDTO> listaDto) {

        for (RequerimientoDocumentalDTO dto : listaDto) {

            Persona persona = personaService.findOne(dto.getIdPersona());

            Solicitud solicitud = solicitudService.findOne(dto.getIdSolicitud());
            RequerimientoDocumental req = new RequerimientoDocumental();
            

            req.setNombre(dto.getNombre());
            req.setTipo_solicitud(dto.getTipo_solicitud());
            req.setEntregado(dto.isEntregado());
            req.setFecha_requerimiento(Timestamp.valueOf(LocalDateTime.now()));
            req.setPersona(persona);
            req.setSolicitud(solicitud);

            requerimientoService.save(req);
        }

        return "Requerimientos guardados correctamente.";
    }
	@PreAuthorize("hasAuthority('CREAR_VERIFICACION')")
	@PostMapping("/verificaciones/nueva")
    public ResponseEntity<?> crearNuevaVerificacion(@RequestBody VerificacionDTO dto) {
        try {
            Verificacion veri = new Verificacion();
            veri.setCumple(false);
            veri.setFecha_radicacion(Date.valueOf(dto.getFecha_radicacion()));
            veri.setNombre_verificacion(dto.getNombreVerificacion());
            veri.setNumero_radicado(dto.getNumeroRadicado());
            veri.setSolicitud(solicitudService.findOne(dto.getIdSolicitud()));
            veri.setVisto(false);
            veri.setFecha_ultima_actualizacion(Date.valueOf(LocalDate.now()));
            
            verificacionService.save(veri);
            return ResponseEntity.ok("Creada con exito");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }
	@PreAuthorize("hasAuthority('GUARDAR_CETIL')")
	@PostMapping("/cetil/guardar-cetil")
	@ResponseBody
    public String guardarcetil(@RequestBody CetilDTO dto) {

		Cetil cetil = new Cetil();
		Verificacion verificacion = verificacionService.findOne(dto.getIdVerificacion());
		/* cetil.setEmpresa(empresaService.findbyNombre(verificacion.getNombre_verificacion()));*/
		
		cetil.setFecha_actualizacion(Date.valueOf(LocalDate.now()));
		cetil.setFecha_cetil(Date.valueOf(dto.getFechaCetil()));
		cetil.setFecha_creacion(Date.valueOf(LocalDate.now()));
		cetil.setNumero_cetil(dto.getNumeroCetil());
		cetil.setVerificacion(verificacion);
		cetil.setSolicitud(verificacion.getSolicitud());
		cetil.setObservacion(dto.getObservacion());
		cetil.setFecha_radicado(Date.valueOf(dto.getFechaRadicado()));
		if(dto.getIdQuyne()!=null) {
			cetil.setQuyne(quyneService.findOne(dto.getIdQuyne()));
			
		}
		cetilService.save(cetil);
		for(int i = 0;i<dto.getRangos().size();i++) {
			RangocetilDTO rango = dto.getRangos().get(i);
			RangoCetil rangocetil = new RangoCetil();
			rangocetil.setFecha_final(Date.valueOf(rango.getFecha_final()));
			rangocetil.setFecha_inicio(Date.valueOf(rango.getFecha_inicio()));
			rangocetil.setCetil(cetil);
			rangoService.save(rangocetil);
		}
		verificacion.setConfirmacion(true);
		verificacionService.save(verificacion);

        return "Requerimientos guardados correctamente.";
    }
	@PreAuthorize("hasAuthority('GUARDAR_CETIL')")
	@PostMapping("/cetil/negarcetil")
	public ResponseEntity<?> negarCetil(@RequestBody NegacionCetilDTO dto) {

	    if (dto.getIdVerificacion() == null)
	        return ResponseEntity.badRequest().body("Falta el ID de verificación.");
	    if (dto.getObservacion() == null || dto.getObservacion().isBlank())
	        return ResponseEntity.badRequest().body("La observación es obligatoria.");

	    Verificacion verificacion = verificacionService.findOne(dto.getIdVerificacion());
	    if (verificacion == null)
	        return ResponseEntity.notFound().build();

	    Solicitud solicitud = solicitudService.findOne(dto.getIdSolicitud());
	    if (solicitud == null)
	        return ResponseEntity.notFound().build();

	    // Crea un Cetil de negación — sin número, sin fecha, sin rangos
	    Cetil cetil = new Cetil();
	    cetil.setVerificacion(verificacion);
	    cetil.setSolicitud(solicitud);
	    cetil.setObservacion("NEGACIÓN CETIL: " + dto.getObservacion());
	    cetil.setFecha_creacion(new Date(System.currentTimeMillis()));
	    cetil.setFecha_actualizacion(new Date(System.currentTimeMillis()));
	    cetil.setFecha_radicado(Date.valueOf(LocalDate.now()));
	    cetil.setFecha_cetil(Date.valueOf(LocalDate.now()));
	    cetil.setNumero_cetil(dto.getObservacion());
	    cetil.setQuyne(null);
	    // Numero y fecha cetil quedan null — indica negación
	    
	    cetilService.save(cetil);
	    verificacion.setConfirmacion(true);
	    verificacionService.save(verificacion);

	    return ResponseEntity.ok("Negación CETIL registrada correctamente.");
	}
	
	@PreAuthorize("hasAuthority('EDITAR_CETIL')")
	@PutMapping("/cetil/editar-cetil")
	@ResponseBody
    public String editarcetil(@RequestBody CetilDTO dto) {

		Cetil cetil = cetilService.findOne(dto.getIdCetil());
		Verificacion verificacion = cetil.getVerificacion();
		/* cetil.setEmpresa(empresaService.findbyNombre(verificacion.getNombre_verificacion()));*/
		
		cetil.setFecha_actualizacion(Date.valueOf(LocalDate.now()));
		cetil.setFecha_cetil(Date.valueOf(dto.getFechaCetil()));
		cetil.setNumero_cetil(dto.getNumeroCetil());
	
		cetil.setObservacion(dto.getObservacion());
		cetil.setFecha_radicado(Date.valueOf(dto.getFechaRadicado()));
		if(dto.getIdQuyne()!=null) {
			cetil.setQuyne(quyneService.findOne(dto.getIdQuyne()));
			
		}
		cetilService.save(cetil);
		for(int i = 0;i<dto.getRangos().size();i++) {
			RangocetilDTO rango = dto.getRangos().get(i);
			RangoCetil rangocetil = rangoService.findOne(rango.getIdRangocetil());
			rangocetil.setFecha_final(Date.valueOf(rango.getFecha_final()));
			rangocetil.setFecha_inicio(Date.valueOf(rango.getFecha_inicio()));
			rangocetil.setCetil(cetil);
			rangoService.save(rangocetil);
		}
		verificacion.setConfirmacion(true);
		verificacionService.save(verificacion);

        return "Requerimientos guardados correctamente.";
    }
	@PreAuthorize("hasAuthority('BUSCAR_CETIL')")
	@GetMapping("/cetil/buscar-cetil/{idVerificacion}")
	@ResponseBody
    public CetilDTO buscarCetil(@PathVariable Long idVerificacion) {
		
		Verificacion verificacion = verificacionService.findOne(idVerificacion);
		Cetil cetil = cetilService.ultimoCetilxVerificacion(idVerificacion);
		List<RangoCetil> rangos = rangoService.listRangosbyCetil(cetil.getId_Cetil());
		List<RangocetilDTO> rangosdto = new ArrayList<RangocetilDTO>();
		for(int i = 0;i<rangos.size();i++) {
			RangocetilDTO nuevor = new RangocetilDTO();
			nuevor.setFecha_final(rangos.get(i).getFecha_final().toLocalDate());
			nuevor.setFecha_inicio(rangos.get(i).getFecha_inicio().toLocalDate());
			nuevor.setIdRangocetil(rangos.get(i).getId_Rangocetil());
			nuevor.setIdCetil(cetil.getId_Cetil());
			rangosdto.add(nuevor);
		}
		
		CetilDTO dto = new CetilDTO();
		dto.setFechaCetil(cetil.getFecha_cetil().toLocalDate());
		dto.setIdVerificacion(idVerificacion);
		dto.setNumeroCetil(cetil.getNumero_cetil());
		dto.setObservacion(cetil.getObservacion());
		dto.setIdSolicitud(cetil.getVerificacion().getSolicitud().getId_Solicitud());
		dto.setFechaRadicado(cetil.getFecha_radicado().toLocalDate());
		dto.setIdCetil(cetil.getId_Cetil());
		dto.setRangos(rangosdto);
		return dto;
	}
	@PreAuthorize("hasAuthority('VER_OBJECION')")
	@GetMapping("/objecion/ver/{idVerificacion}")
	@ResponseBody
    public ObjecionDTO buscarObjecion(@PathVariable Long idVerificacion) {
			
		Objecion o = objecionService.obyverificacion(idVerificacion);
		ObjecionDTO dto = new ObjecionDTO();
		dto.setDescripcionSolucion(o.getSolucion());
		if(o.getFecha_objecion()!=null) {
			dto.setFechaObjecion(o.getFecha_objecion().toLocalDate());
		}
		if(o.getFecha_respuesta()!=null) {
			dto.setFechaRespuesta(o.getFecha_respuesta().toLocalDate());
		}
		dto.setIdActuacion(o.getActuacion().getId_Actuacion());
		dto.setIdObjecion(o.getId_Objecion());
		dto.setIdSolicitud(o.getSolicitud().getId_Solicitud());
		if(o.getVerificacion()!=null) {
			dto.setIdVerificacion(o.getVerificacion().getId_Verificacion());
			
		}
		dto.setNombreActuacion(o.getActuacion().getNombre_actuacion());
		dto.setNumeroRadicado(o.getNumero_radicado());
		dto.setNumeroRadicadoRespuesta(o.getNumero_radicado_solucion());
		dto.setObservacion(o.getObservacion());
		dto.setTerminado(o.isTerminado());
	
		return dto;
	}
	@PreAuthorize("hasAuthority('RESOLVER_OBJECION')")
	@PostMapping("/objecion/resolver")
	@ResponseBody
	public ResponseEntity<?> resolverObjecion(@RequestBody ObjecionDTO dto) {

	    try {
	        Objecion objecion = objecionService.findOne(dto.getIdObjecion());
	        objecion.setFecha_respuesta(Date.valueOf(dto.getFechaRespuesta()));
	        objecion.setFecha_solucion(Date.valueOf(dto.getFechaRespuesta()));
	        objecion.setNumero_radicado_solucion(dto.getNumeroRadicadoRespuesta());
	        objecion.setSolucion(dto.getDescripcionSolucion());
	        objecion.setTerminado(true);
	        objecionService.save(objecion);
	        if(objecion.getVerificacion()!=null) {
	        	Verificacion verificacion = objecion.getVerificacion();
		        verificacion.setObjetado(false);
		        verificacionService.save(verificacion);
		        
	        }
	        return ResponseEntity.ok("Objeción resuelta correctamente");

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error al resolver objeción: " + e.getMessage());
	    }
	}
	@PreAuthorize("hasAuthority('LISTAR_OBJECIONES')")
	@GetMapping("/objeciones/{id}")
	@ResponseBody
    public List<ObjecionDTO> buscarObjeciones(@PathVariable Long id) {
	
		List<Objecion> obs = objecionService.obsbysolicitud(id);
		List<ObjecionDTO> obsdto = new ArrayList<ObjecionDTO>();
		for(int i = 0;i<obs.size();i++) {
			ObjecionDTO o = new ObjecionDTO();
			Objecion ob = obs.get(i);
			o.setDescripcionSolucion(ob.getSolucion());
			o.setFechaObjecion(ob.getFecha_objecion().toLocalDate());
			if(ob.getFecha_respuesta()!=null) {
				o.setFechaRespuesta(ob.getFecha_respuesta().toLocalDate());
			}
			o.setIdActuacion(ob.getActuacion().getId_Actuacion());
			if(ob.getVerificacion()!=null) {
				o.setIdVerificacion(ob.getVerificacion().getId_Verificacion());
				
			}
			o.setNumeroRadicado(ob.getNumero_radicado());
			o.setNumeroRadicadoRespuesta(ob.getNumero_radicado_solucion());
			o.setObservacion(ob.getObservacion());
			o.setNombreActuacion(ob.getActuacion().getNombre_actuacion());
			o.setIdObjecion(ob.getId_Objecion());
			o.setTerminado(ob.isTerminado());
			obsdto.add(o);
		}
		
	
		return obsdto;
	}
	@PreAuthorize("hasAuthority('LISTAR_ACTUACIONES')")
	@GetMapping("/actuaciones/listar")
	@ResponseBody
    public List<ActuacionDTO> buscarActuaciones() {
		
		List<Actuacion> actuaciones = actuacionService.listActuaciones();
		List<ActuacionDTO> dtos = new ArrayList<ActuacionDTO>();
		for(int i = 0;actuaciones.size()>i;i++) {
			ActuacionDTO dto = new ActuacionDTO();
			Actuacion a = actuaciones.get(i);
			dto.setIdActuacion(a.getId_Actuacion());
			dto.setIdDireccion(a.getDireccion().getId_Direccion());
			dto.setNombre(a.getNombre_actuacion());
			dtos.add(dto);
		}
		return dtos;
	}
	@PreAuthorize("hasAuthority('LISTAR_RADICADOS')")
	@GetMapping("/radicados/{idSolicitud}")
	@ResponseBody
    public List<QuyneDTO> buscarQuynes(@PathVariable Long idSolicitud) {
			
		List<Quyne> quynes = quyneService.findBySolicitud(idSolicitud);
		List<QuyneDTO> dtos = new ArrayList<QuyneDTO>();
		for(int i = 0;quynes.size()>i;i++) {
			QuyneDTO dto = new QuyneDTO();
			Quyne q = quynes.get(i);
			dto.setAsunto(q.getAsunto());
			dto.setIdQuyne(q.getId_Quyne());
			dto.setIdSolicitud(q.getSolicitud().getId_Solicitud());
			dto.setQuyne(q.getQuyne());
			dtos.add(dto);
		}
		return dtos;
	}
	@PreAuthorize("hasAuthority('GUARDAR_OBJECION')")
	@PostMapping("/objecion/guardar")
	@ResponseBody
    public ResponseEntity<?> guardarObjecion(@RequestBody ObjecionDTO dto) {
        try {
        	
            Objecion saved = new Objecion();
            saved.setActuacion(actuacionService.findOne(dto.getIdActuacion()));
            saved.setEstado(0);
            saved.setFecha_objecion(Date.valueOf(dto.getFechaObjecion()));
            saved.setObservacion(dto.getObservacion());
            saved.setFecha_radicacion(Date.valueOf(dto.getFechaObjecion()));
            saved.setFecha_creacion(Date.valueOf(LocalDate.now()));
            saved.setFecha_actualizacion(Date.valueOf(LocalDate.now()));
            saved.setNumero_radicado(dto.getNumeroRadicado());
            saved.setTerminado(false);
            saved.setSolicitud(solicitudService.findOne(dto.getIdSolicitud()));
            objecionService.save(saved);
            if(dto.getIdVerificacion()!=null) {
            	Verificacion verificacion = verificacionService.findOne(dto.getIdVerificacion());
                verificacion.setObjetado(true);
                verificacionService.save(verificacion);
            }
            
            
            return ResponseEntity.ok("Guardado con éxito");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al guardar objeción: " + e.getMessage());
        }
    }
	@PreAuthorize("hasAuthority('LISTAR_RESPUESTAS')")
	@GetMapping("/respuestas/{id}")
	@ResponseBody
    public List<RespuestaDTO> buscarRespuestas(@PathVariable Long id) {
	
		List<Repuesta> rtas = respuestaService.rtaxSolicitud(id);
		List<RespuestaDTO> rs = new ArrayList<RespuestaDTO>();
		for(int i = 0;i<rtas.size();i++) {
			RespuestaDTO r = new RespuestaDTO();
			Repuesta rb = rtas.get(i);
			r.setDestinatario(rb.getDestinatario());
			r.setFechaRadicado(rb.getFecha_radicado().toLocalDate());
			r.setIdRespuesta(rb.getId_Respuesta());
			r.setIdSolicitud(rb.getSolicitud().getId_Solicitud());
			if(rb.getVerificacion()!=null) {
				r.setIdVerificacion(rb.getVerificacion().getId_Verificacion());
				
			}
			r.setNombre(rb.getNombre_respuesta());
			r.setNumeroRadicado(rb.getNumero_radicado());
			List<QuyneDTO> nuevos = new ArrayList<QuyneDTO>();
			for(int j = 0;j<rb.getQuynes().size();j++) {
				Quyne quyne = rb.getQuynes().get(j);
				QuyneDTO q = new QuyneDTO();
				q.setAsunto(quyne.getAsunto());
				q.setIdQuyne(quyne.getId_Quyne());
				q.setIdSolicitud(quyne.getSolicitud().getId_Solicitud());
				q.setQuyne(quyne.getQuyne());
				nuevos.add(q);
			}
			r.setAsuntos(nuevos);
			rs.add(r);
		}
		
	
		return rs;
	}
	@PreAuthorize("hasAuthority('GUARDAR_RESPUESTA')")
	@PostMapping("/nuevarespuesta")
	@ResponseBody
	public ResponseEntity<?> guardarRespuesta(@RequestBody RespuestaDTO dto) {
	    try {
	        Repuesta rta = new Repuesta();

	        if(dto.getIdVerificacion() != null) {
	            Verificacion verificacion = verificacionService.findOne(dto.getIdVerificacion());
	            rta.setVerificacion(verificacion);
	        }

	        rta.setDescripcion(dto.getNombre());
	        rta.setFecha_creacion(Date.valueOf(LocalDate.now()));
	        rta.setFecha_radicado(Date.valueOf(dto.getFechaRadicado()));
	        rta.setNombre_respuesta(dto.getNombre());
	        rta.setNumero_radicado(dto.getNumeroRadicado());
	        rta.setSolicitud(solicitudService.findOne(dto.getIdSolicitud()));
	        rta.setDestinatario(dto.getDestinatario());

	        // ✅ Guardar PRIMERO para obtener el ID
	        respuestaService.save(rta);

	        // ✅ Ahora sí asignar los Quynes
	        if (dto.getQuynes() != null && !dto.getQuynes().isEmpty()) {
	            List<Quyne> quynes = new ArrayList<>();
	            for (Long qId : dto.getQuynes()) {
	                Quyne q = quyneService.findOne(qId);
	                q.setRespuesta(rta); // rta ya tiene ID
	                quyneService.save(q);
	                quynes.add(q);
	            }
	            rta.setQuynes(quynes);
	            respuestaService.save(rta); // actualizar con la lista
	        }

	        return ResponseEntity.ok("Respuesta guardada con éxito");

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body("Error al guardar respuesta: " + e.getMessage());
	    }
	}
	@PreAuthorize("hasAuthority('HISTORICO_ESTUDIO')")
	@GetMapping("/timeline/{id}")
	@ResponseBody
	public List<HistorialDTO> obtenerHistorial(@PathVariable Long id) {

	    List<HistorialDTO> timeline = new ArrayList<>();

	    // ========= SOLICITUD =========
	    Solicitud sol = solicitudService.findOne(id);
	    if (sol != null) {

	        Long idResp = sol.getResponsablereparto() != null ? sol.getResponsablereparto().getId_Usuario() : null;
	        String nombreResp = (sol.getResponsablereparto() != null)
	                ? sol.getResponsablereparto().getNombre() + " " + sol.getResponsablereparto().getApellido()
	                : "N/A";

	        agregar(timeline, "Solicitud inicial", "Fecha radicación",
	                sol.getFecha_radicacion(), sol.getId_Solicitud(), true, idResp, nombreResp,"Radicado",sol.getQuyne());

	        agregar(timeline, "Recibido en oficina", "Fecha recibido",
	                sol.getFecha_recibido(), sol.getId_Solicitud(), true, idResp, nombreResp,"Recibido en oficina",sol.getQuyne());

	        agregar(timeline, "Registrado en archivo", "Asignación archivo",
	                sol.getFecha_asignacion_archivo(), sol.getId_Solicitud(), true, idResp, nombreResp,"Gestión en archivo",sol.getQuyne());

	        agregar(timeline, "Asignación a profesional", "Asignación personal",
	                sol.getFecha_asignacion_personal(), sol.getId_Solicitud(), true, idResp, nombreResp,"Asignado a profesional",sol.getQuyne());
	    }

	    // ========= VERIFICACIONES =========
	    List<Verificacion> verifs = Optional.ofNullable(
	            verificacionService.listVerificacionbySolicitud(id)
	    ).orElse(Collections.emptyList());

	    for (Verificacion v : verifs) {

	        Long idUsuario = (v.getSolicitud() != null && v.getSolicitud().getUsuario() != null)
	                ? v.getSolicitud().getUsuario().getId_Usuario()
	                : null;

	        String nombreUsuario = (v.getSolicitud() != null && v.getSolicitud().getUsuario() != null)
	                ? v.getSolicitud().getUsuario().getNombre() + " " + v.getSolicitud().getUsuario().getApellido()
	                : "N/A";

	        agregar(timeline, "Verificación", v.getNombre_verificacion(),
	                v.getFecha_radicacion(), v.getId_Verificacion(),
	                v.isCumple(), idUsuario, nombreUsuario,v.getObservacion(),v.getNumero_radicado());
	        
	        if(v.isConfirmacion()) {
	        	Cetil cetil = cetilService.ultimoCetilxVerificacion(v.getId_Verificacion());
	        	agregar(timeline, "Cetil añadido","Cetil "+ cetil.getVerificacion().getNombre_verificacion(),
	 	                cetil.getFecha_cetil(), cetil.getId_Cetil(),
	 	                true, idUsuario, nombreUsuario,cetil.getObservacion()+ " rango "+cetil.getRangosFecha().toString(),cetil.getNumero_cetil());
	        }
	        
	        if(v.isCumple()) {
	        	 agregar(timeline, "Verificación terminada", v.getNombre_verificacion(),
	 	                v.getFecha_ultima_actualizacion(), v.getId_Verificacion(),
	 	                v.isCumple(), idUsuario, nombreUsuario,v.getObservacion(),v.getNumero_radicado());
	 	       
	        }
	    }

	    // ========= OBJECIONES =========
	    List<Objecion> obj = Optional.ofNullable(
	            objecionService.obsbysolicitud(id)
	    ).orElse(Collections.emptyList());

	    for (Objecion o : obj) {

	        Long idUsuario = (o.getVerificacion() != null &&
	                          o.getVerificacion().getSolicitud() != null &&
	                          o.getVerificacion().getSolicitud().getUsuario() != null)
	                ? o.getVerificacion().getSolicitud().getUsuario().getId_Usuario()
	                : null;

	        String nombreUsuario = (o.getVerificacion() != null &&
	                                o.getVerificacion().getSolicitud() != null &&
	                                o.getVerificacion().getSolicitud().getUsuario() != null)
	                ? o.getVerificacion().getSolicitud().getUsuario().getNombre() + " " +
	                  o.getVerificacion().getSolicitud().getUsuario().getApellido()
	                : "N/A";

	        agregar(timeline, "Objeción",
	                o.getActuacion() != null ? o.getActuacion().getNombre_actuacion() : "Sin nombre",
	                o.getFecha_objecion(), o.getId_Objecion(),
	                false, idUsuario, nombreUsuario,o.getObservacion(),o.getNumero_radicado());
	        if(o.isTerminado()) {
	        	agregar(timeline, "Objeción resuelta",
		                o.getActuacion() != null ? o.getActuacion().getNombre_actuacion() : "Sin nombre",
		                o.getFecha_solucion(), o.getId_Objecion(),
		                true, idUsuario, nombreUsuario,o.getSolucion(),o.getNumero_radicado());
		        
	        }
	        
	        
	    }

	    // ========= REQUERIMIENTOS DOCUMENTALES =========
	    List<RequerimientoDocumental> req = Optional.ofNullable(
	            requerimientoService.listarxSolicitud(id)
	    ).orElse(Collections.emptyList());

	    for (RequerimientoDocumental r : req) {

	        Date fechaReq = r.getFecha_requerimiento() != null
	                ? Date.valueOf(r.getFecha_requerimiento().toLocalDateTime().toLocalDate())
	                : null;

	        Date fechaSol = r.getFecha_solucion() != null
	                ? Date.valueOf(r.getFecha_solucion().toLocalDateTime().toLocalDate())
	                : null;

	        agregar(timeline, "Requerimiento documental", r.getNombre(),
	                fechaReq, r.getId_Requerimiento(), r.isEntregado(), 1L, "N/A","Requerimiento pendiente",String.valueOf(r.getFecha_requerimiento()));

	        agregar(timeline, "Requerimiento documental entregado", r.getNombre(),
	                fechaSol, r.getId_Requerimiento(), r.isEntregado(), 1L, "N/A","Requerimiento entregado",String.valueOf(r.getFecha_solucion()));
	    }

	 // ========= RESPUESTAS =========
	    List<Repuesta> rta = Optional.ofNullable(
	            respuestaService.rtaxSolicitud(id)
	    ).orElse(Collections.emptyList());

	    for (Repuesta re : rta) {

	        Date fechaReq = re.getFecha_radicado() != null
	                ? Date.valueOf(re.getFecha_radicado().toLocalDate())
	                : null;

	       
	        agregar(timeline, "Respuesta creada", re.getNombre_respuesta(),
	                fechaReq, re.getId_Respuesta(), true, 1L, "N/A",re.getDescripcion()+" a " +re.getDestinatario(),re.getNumero_radicado());

	       	    }
	    // ========= QUYNE =========
	    List<Quyne> quynes = Optional.ofNullable(
	            quyneService.findBySolicitud(id)
	    ).orElse(Collections.emptyList());

	    for (Quyne q : quynes) {

	        Long idUsuario = q.getUsuario() != null ? q.getUsuario().getId_Usuario() : null;
	        String nombreUsuario = q.getUsuario() != null
	                ? q.getUsuario().getNombre() + " " + q.getUsuario().getApellido()
	                : "N/A";

	        agregar(timeline, "Quyne",
	                q.getQuyne() + " " + q.getAsunto(),
	                q.getFecha_radicacion(),
	                q.getId_Quyne(),
	                true,
	                idUsuario,
	                nombreUsuario,q.getAsunto(),q.getQuyne());
	    }

	    // ========= ORDENAR =========
	    timeline.sort(Comparator.comparing(HistorialDTO::getFecha));

	    return timeline;
	}

	private void agregar(List<HistorialDTO> list, String tipo, String nombre, Date fecha, Long id,boolean cumple,Long idusuario, String responsable, String descripcion,String radicado) {
	    if (fecha != null) {
	    	HistorialDTO historial = new HistorialDTO();
	    	historial.setCumple(cumple);
	    	historial.setFecha(fecha.toLocalDate());
	    	historial.setIdItem(id);
	    	historial.setIdUsuario(idusuario);
	    	historial.setNombre(nombre);
	    	historial.setResponsable(responsable);
	    	historial.setTipo(tipo);
	    	historial.setDescripcion(descripcion);
	    	historial.setRadicado(radicado);
	    	list.add(historial);
	    	
	    }
	        
	}
	
	@PreAuthorize("hasAuthority('HISTORICO_ESTUDIO')")
	@GetMapping("/timeline/cedula/{cedula}")
	@ResponseBody
	public List<HistorialDTO> obtenerHistorialPorCedula(@PathVariable String cedula) {

	    List<Solicitud> solicitudes = solicitudService.findByPersonaNumeroDocumento(cedula);

	    if (solicitudes == null || solicitudes.isEmpty()) {
	        return Collections.emptyList();
	    }

	    List<HistorialDTO> timeline = new ArrayList<>();

	    for (Solicitud sol : solicitudes) {
	        // Reutiliza la misma lógica ya existente por cada solicitud encontrada
	        List<HistorialDTO> parcial = obtenerHistorial(sol.getId_Solicitud());
	        timeline.addAll(parcial);
	    }

	    timeline.sort(Comparator.comparing(HistorialDTO::getFecha));
	    return timeline;
	}
	
	@PreAuthorize("hasAuthority('VALIDAR_ESTUDIO')")
	@GetMapping("/estudio/validar/{idSolicitud}")
    public ResponseEntity<String> validar(@PathVariable Long idSolicitud) {
        
		String resultado = validarEstudio(idSolicitud);

		if (!resultado.startsWith("OK")) {
		    return ResponseEntity.badRequest().body(resultado);
		}

		return ResponseEntity.ok(resultado);

    }
	public String validarEstudio(Long idSolicitud) {

        // 1. Verificaciones de la solicitud
        List<Verificacion> verificaciones = verificacionService.listVerificacionbySolicitud(idSolicitud);

        // 2. CETIL asociados a verificaciones
        List<Cetil> cetiles = cetilService.cetilesporSolicitud(idSolicitud);

        // 3. Objeciones
        List<Objecion> objeciones = objecionService.obsbysolicitud(idSolicitud);

        // 4. Requerimientos documentales
        List<RequerimientoDocumental> requerimientos =
                requerimientoService.listarxSolicitud(idSolicitud);

        // --------------------------------------------------
        // ✔ REGLA 1: Verificaciones sin CETIL asociado SOLO si checklist = false
        boolean existenVerificacionesSinCetil = verificaciones.stream()
                .filter(v -> !v.isChecklist())   // solo las que tienen checklist = false
                .anyMatch(v ->
                        cetiles.stream()
                                .noneMatch(c -> c.getVerificacion().getId_Verificacion()
                                        .equals(v.getId_Verificacion()))
                );

        if (existenVerificacionesSinCetil) {
            return "Existen verificaciones de historia laboral sin CETIL asociado.";
        }

        // --------------------------------------------------
        // REGLA 2: Objeciones sin solucionar
        boolean hayObjecionesNoSolucionadas = objeciones.stream()
                .anyMatch(o -> !o.isTerminado() || o.getFecha_solucion() == null);

        if (hayObjecionesNoSolucionadas) {
            return "Existen objeciones sin solucionar.";
        }

        // --------------------------------------------------
        // REGLA 3: Todas las verificaciones checklist deben ser TRUE
        boolean algunChecklistFalso = verificaciones.stream()
                .anyMatch(v -> v.isChecklist() && !v.isCumple());

        if (algunChecklistFalso) {
            return "No cumple checklist inicial";
        }

        // --------------------------------------------------
        // REGLA 4: Debe existir al menos una verificación con CETIL
        boolean existeCetil = !cetiles.isEmpty();

        if (!existeCetil) {
            return "No existen verificaciones con CETIL asociado.";
        }

        // --------------------------------------------------
        // REGLA 5: Requerimientos documentales deben estar entregados
        boolean algunRequerimientoPendiente = requerimientos.stream()
                .anyMatch(r -> !r.isEntregado());

        if (algunRequerimientoPendiente) {
            return "Existen requerimientos documentales sin entregar.";
        }
        
     // --------------------------------------------------
     // REGLA 6: Requerimientos especiales con fecha no mayor a 8 días
     List<String> nombresEspeciales = Arrays.asList(
             "Actualización y capitalizacion",
             "Liquidacion"
     );

     List<String> erroresRequerimientos = new ArrayList<>();

     for (String nombreReq : nombresEspeciales) {

         // Buscar requerimiento por nombre en la lista ya cargada
         Optional<RequerimientoDocumental> req = requerimientos.stream()
                 .filter(r -> r.getNombre() != null &&
                              r.getNombre().equalsIgnoreCase(nombreReq))
                 .findFirst();

         if (req.isEmpty()) {
             // Caso 1: No existe — debe solicitarlo
             erroresRequerimientos.add(
                 "El requerimiento \"" + nombreReq + "\" no ha sido solicitado. " +
                 "Por favor, genere la solicitud antes de continuar."
             );
         } else {
             RequerimientoDocumental r = req.get();

             if (!r.isEntregado() || r.getFecha_solucion() == null) {
                 // Caso 2: Solicitado pero no entregado
                 erroresRequerimientos.add(
                     "El requerimiento \"" + nombreReq + "\" fue solicitado " +
                     "el " + r.getFecha_requerimiento().toLocalDateTime().toLocalDate() +
                     " pero aún no ha sido entregado."
                 );
             } else {
                 // Caso 3: Entregado — verificar que no hayan pasado más de 8 días
                 LocalDate fechaSolucion = r.getFecha_solucion()
                         .toLocalDateTime().toLocalDate();
                 long diasTranscurridos = ChronoUnit.DAYS.between(fechaSolucion, LocalDate.now());

                 if (diasTranscurridos > 8) {
                     erroresRequerimientos.add(
                         "El requerimiento \"" + nombreReq + "\" fue entregado el " +
                         fechaSolucion + " pero han transcurrido " + diasTranscurridos +
                         " días calendario. Debe solicitar una actualización."
                     );
                 }
             }
         }
     }

     if (!erroresRequerimientos.isEmpty()) {
         return String.join(" | ", erroresRequerimientos);
     }
        
        Estudio e = new Estudio();
        Solicitud s = solicitudService.findOne(idSolicitud);
        e.setCausal(s.getCausal());
        e.setChecklistdocumentos("Cumple documentos");
        e.setCumpledocumentos(true);
        e.setLiquidacion(true);
        e.setReliquidacion(false);
        e.setSolicitud(s);
        e.setObservacion("Creado con exito");
        LocalDate now = LocalDate.now();
        e.setFecha_actualizacion(Date.valueOf(now));
        e.setFecha_envio(Date.valueOf(now));
        estudioService.save(e);
        // --------------------------------------------------
        // TODO OK
        
        Proyeccion p = new Proyeccion();
        p.setActo_administrativo(false);
        p.setChecklistfirmas("Sin firmas");
        p.setEstado("ESTUDIO COMPLETADO");
        p.setExpediente(false);
        p.setNumero_resolucion(null);
        p.setReporte_plataforma(false);
        p.setSolicitud(s);
        p.setTipo_resolucion(null);
        p.setValor_capitalizacion(0);
        p.setValor_resolucion(0);
        p.setEnviado(false);
        p.setRedimido(false);
        p.setTerminado(false);
        proyeccionService.save(p);
        return "OK, estudio completado";
    }
	
	@PreAuthorize("hasAuthority('GUARDAR_RESPUESTA')")
	@PostMapping("/nuevarespuestadirecta")
	@ResponseBody
	public ResponseEntity<?> crearRespuestaDirecta(@RequestBody RespuestaDTO dto) {

	    // Validaciones básicas
	    if (dto.getIdSolicitud() == null)
	        return ResponseEntity.badRequest().body("Falta el ID de la solicitud.");
	    if (dto.getNombre() == null || dto.getNombre().isBlank())
	        return ResponseEntity.badRequest().body("El nombre de la respuesta es obligatorio.");
	    if (dto.getDestinatario() == null || dto.getDestinatario().isBlank())
	        return ResponseEntity.badRequest().body("El destinatario es obligatorio.");

	    Solicitud sol = solicitudService.findOne(dto.getIdSolicitud());
	    if (sol == null)
	        return ResponseEntity.notFound().build();

	    // Solo solicitudes directas pueden usar este endpoint
	    if (sol.getAfp() == null ||
	        !"SOLICITUD_DIRECTA".equalsIgnoreCase(sol.getAfp().getNombre())) {
	        return ResponseEntity.status(HttpStatus.FORBIDDEN)
	                .body("Esta solicitud no es de tipo SOLICITUD_DIRECTA.");
	    }

	    // Crear la respuesta
	    Repuesta respuesta = new Repuesta();
	    respuesta.setSolicitud(sol);
	    respuesta.setNombre_respuesta(dto.getNombre());
	    respuesta.setDestinatario(dto.getDestinatario());
	    respuesta.setNumero_radicado(dto.getNumeroRadicado());
	    respuesta.setFecha_creacion(new Date(System.currentTimeMillis()));

	    if (dto.getFechaRadicado() != null && dto.getFechaRadicado()!=null) {
	        respuesta.setFecha_radicado(
	            Date.valueOf(dto.getFechaRadicado())
	        );
	    }

	    // Asociar quynes seleccionados
	    if (dto.getQuynes() != null && !dto.getQuynes().isEmpty()) {
	        List<Quyne> quynesAsociados = dto.getQuynes().stream()
	            .map(idQ -> quyneService.findOne(idQ))
	            .filter(q -> q != null)
	            .collect(Collectors.toList());

	        quynesAsociados.forEach(q -> q.setRespuesta(respuesta));
	        respuesta.setQuynes(quynesAsociados);
	    }

	    respuestaService.save(respuesta);

	    // Marcar solicitud como terminada
	    sol.setEstado("FINALIZADA SOLICITUD DIRECTA");
	    solicitudService.save(sol);

	    return ResponseEntity.ok("Respuesta creada y solicitud finalizada correctamente.");
	}
	
}
