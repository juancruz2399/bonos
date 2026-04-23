package com.pensiones.Controllers;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.web.csrf.CsrfToken;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.HashMap;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import com.pensiones.DTO.ActualizarQuyneRequest;
import com.pensiones.DTO.PersonaDTO;
import com.pensiones.DTO.PrestacionDTO;
import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.DTO.UsuarioDTO;
import com.pensiones.Entity.Persona;
import com.pensiones.Entity.Prestacion;
import com.pensiones.Entity.Afp;
import com.pensiones.Entity.Empresa;
import com.pensiones.Entity.Eps;
import com.pensiones.Entity.Quyne;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Entity.Usuario;
import com.pensiones.Entity.Municipio;
import com.pensiones.Service.AfpService;
import com.pensiones.Service.EmpresaService;
import com.pensiones.Service.PersonaService;
import com.pensiones.Service.PrestacionService;
import com.pensiones.Service.QuyneService;
import com.pensiones.Service.SolicitudService;
import com.pensiones.Service.UsuarioService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Controller
@RequestMapping
public class RegistroController {
	
	@Autowired
	private PersonaService personaService;
	
	@Autowired
	private SolicitudService solicitudService;
	
	@Autowired
	private PrestacionService prestacionService;
	
	@Autowired
	private UsuarioService usuarioService;
	
	@Autowired
	private EmpresaService empresaService;
	
	@Autowired
	private AfpService afpService;
	
	@Autowired
	private QuyneService quyneService;
	
	@PersistenceContext
	private EntityManager entityManager;
	
	@GetMapping("/csrf")
	@ResponseBody
	public CsrfToken csrf(CsrfToken token) {
	    return token;
	}

	@GetMapping({"","/"})
	public String index(Model model) {
		model.addAttribute("bienvenido","hola");
		return "redirect:/home";
	}
	@PreAuthorize("hasAuthority('PANEL_PRINCIPAL')")
	@GetMapping("/home")
	public String home(Model model) {
	
		model.addAttribute("afps", afpService.listAfps());
		model.addAttribute("prestaciones", prestacionService.listPrestacion());
		model.addAttribute("usuarios", usuarioService.listUsuarios());
		
	return "boardhome";
	}
	@PreAuthorize("hasAuthority('CREAR_NUEVA_PERSONA')")
	@PostMapping("/nuevapersona")
	@ResponseBody
	public ResponseEntity<?> guardarPersonas(@RequestBody List<PersonaDTO> personasDto) {

	    List<String> documentosEnviados = personasDto.stream()
	        .map(PersonaDTO::getNumeroDocumento)
	        .filter(Objects::nonNull)
	        .collect(Collectors.toList());

	    List<String> documentosRepetidos = personaService.findDocumentosRepetidos(documentosEnviados);

	    if (!documentosRepetidos.isEmpty()) {
	        Map<String, Object> error = new HashMap<>();
	        error.put("mensaje", "Existen personas con cédula ya registrada");
	        error.put("documentosRepetidos", documentosRepetidos);
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	    }

	    List<Persona> personas = new ArrayList<>();
	    for (PersonaDTO dto : personasDto) {
	        Persona p = new Persona();
	        p.setPrimerNombre(dto.getPrimerNombre());
	        p.setSegundoNombre(dto.getSegundoNombre());
	        p.setPrimerApellido(dto.getPrimerApellido());
	        p.setSegundoApellido(dto.getSegundoApellido());
	        p.setTipoDocumento(dto.getTipoDocumento());
	        p.setNumeroDocumento(dto.getNumeroDocumento());
	        p.setGenero(dto.getGenero());

	        // ✅ getReference() en vez de new — evita detached entity
	        if (dto.getAfpId() != null)
	            p.setAfp(entityManager.getReference(Afp.class, dto.getAfpId()));

	        if (dto.getEpsId() != null)
	            p.setEps(entityManager.getReference(Eps.class, dto.getEpsId()));

	        if (dto.getMunicipioId() != null)
	            p.setMunicipio(entityManager.getReference(Municipio.class, dto.getMunicipioId()));

	        personas.add(p);
	    }

	    personaService.saveAll(personas);
	    return ResponseEntity.ok("Guardado exitoso");
	}
	@PreAuthorize("hasAuthority('BUSCAR_PERSONA')")
	@GetMapping("/personas/buscar")
    public ResponseEntity<List<Map<String, Object>>> buscarPersonas(@RequestParam("q") String query) {
        try {
            List<Persona> personas = personaService.buscarPorDocumentoNombre(query);

            List<Map<String, Object>> resultado = personas.stream()
                    .map(p -> {
                        Map<String, Object> map = new HashMap<>();
                        map.put("id", p.getId_Persona());
                        map.put("text", p.getNumeroDocumento() + " - " 
                                + p.getPrimerNombre() + " " + p.getPrimerApellido());
                        return map;
                    })
                    .toList();

            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
	@PreAuthorize("hasAuthority('CREAR_NUEVA_SOLICITUD')")
	@PostMapping("/nuevasolicitud")
	public ResponseEntity<?> guardarSolicitudes(@RequestBody List<SolicitudDTO> solicitudes) {

	    try {

	        List<String> resultados = new ArrayList<>();

	        for (SolicitudDTO dto : solicitudes) {

	            // ===============================
	            // NUEVA SOLICITUD
	            // ===============================
	            if (dto.isNuevo()) {

	                Solicitud solicitud = new Solicitud();

	                Persona persona = personaService.findOne(dto.getIdPersona());
	                Afp afp = afpService.findOne(dto.getIdAfp());

	                solicitud.setPersona(persona);
	                solicitud.setAfp(afp);
	                solicitud.setArea(null);
	                solicitud.setUsuario(null);
	                solicitud.setResponsablereparto(usuarioService.findOne(dto.getIdResponsable()));

	                solicitud.setTipo_solicitud(dto.getTipoSolicitud());
	                solicitud.setQuyne(dto.getQuyne());
	                solicitud.setFecha_radicacion(Date.valueOf(dto.getFechaRadicacion()));
	                solicitud.setFecha_recibido(Date.valueOf(dto.getFechaRecibido()));
	                solicitud.setFolios(dto.getFolios());
	                solicitud.setNuevo(true);
	                solicitud.setObservaciones(dto.getObservaciones());
	                solicitud.setDetalle(dto.getDetalle());
	                solicitud.setEstado(dto.getEstado());
	                solicitud.setPrestacion(prestacionService.findOne(dto.getPrestacion()));
	                solicitud.setFecha_actualizacion(Timestamp.valueOf(LocalDateTime.now()));
	                solicitud.setAnulado(false);
	                solicitud.setProyeccion_terminada(false);
	                solicitud.setRedimido(false);
	                solicitud.setAsunto(dto.getAsunto());
	                solicitud.setTipo_solicitud(dto.getTipoSolicitud());
	                solicitudService.save(solicitud);

	                resultados.add("Solicitud guardada para persona ID " + dto.getIdPersona());
	            }

	            // ===============================
	            // QUYNE
	            // ===============================
	            Quyne quyne = new Quyne();

                Persona persona = personaService.findOne(dto.getIdPersona());
                Empresa empresa = empresaService.findOne(dto.getIdAfp());

                // 🔹 Buscar última solicitud UNA SOLA VEZ
                Solicitud ultima = solicitudService
                        .ultimaSolicitudPersona(persona.getId_Persona());

                if (ultima == null) {
                    resultados.add(
                        "⚠️ No existe solicitud previa para persona ID "
                        + dto.getIdPersona()
                        + " — Quyne NO guardado"
                    );
                    continue; // ← sigue con el siguiente DTO
                }

                quyne.setEmpresa(empresa);
                quyne.setTipo(dto.getTipoSolicitud());
                quyne.setSolicitud(ultima);
                quyne.setUsuario(ultima.getUsuario());
                quyne.setResponsablereparto(usuarioService.findOne(dto.getIdResponsable()));

                quyne.setQuyne(dto.getQuyne());
                quyne.setAsunto(dto.getAsunto());
                quyne.setFolios(dto.getFolios());
                quyne.setNuevo(false);
                quyne.setPrestacion(prestacionService.findOne(dto.getPrestacion()));

                quyne.setFecha_radicacion(Date.valueOf(dto.getFechaRadicacion()));
                quyne.setFecha_recibido(Date.valueOf(dto.getFechaRecibido()));
                quyne.setFecha_asignacion_archivo(Date.valueOf(dto.getFechaRecibido()));
                quyne.setFecha_asignacion_personal(Date.valueOf(LocalDate.now()));
                quyne.setFecha_actualizacion(Timestamp.valueOf(LocalDateTime.now()));

                quyneService.save(quyne);

                resultados.add("Quyne guardado para persona ID " + dto.getIdPersona());
	        }

	        return ResponseEntity.ok(resultados);

	    } catch (Exception e) {
	        e.printStackTrace();

	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error al guardar las solicitudes: " + e.getMessage());
	    }
	}
	
	@GetMapping("/devoluciones")
	@ResponseBody
	public List<SolicitudDTO> obtenerDevoluciones() {

	    return solicitudService.obtenerDevoluciones();
	}
	
	@PutMapping("/devoluciones/actualizar")
	public ResponseEntity<?> actualizarDevolucion(@RequestBody SolicitudDTO dto) {

	    Solicitud s = solicitudService.findOne(dto.getIdSolicitud());

	    s.setQuyne(dto.getQuyne());
	    s.setFecha_radicacion(Date.valueOf(dto.getFechaRadicacion()));

	    // 🔥 CLAVE: REASIGNAR
	    if (dto.getIdResponsable() != null) {
	        Usuario u = usuarioService.findOne(dto.getIdResponsable());
	        s.setResponsablereparto(u);
	        
	    }
	    if (dto.getPrestacion() != null) {
	        Prestacion p = prestacionService.findOne(dto.getPrestacion());
	        s.setPrestacion(p);
	    }

	    solicitudService.save(s);

	    return ResponseEntity.ok().build();
	}
	
	@GetMapping("/usuarios/responsables")
	@ResponseBody
	public List<UsuarioDTO> listarResponsables() {
		List<Usuario> users = usuarioService.listUsuarios();
		List<UsuarioDTO> usuarios = new ArrayList<UsuarioDTO>();
		for(int i = 0;users.size()>i;i++) {
			UsuarioDTO dto = new UsuarioDTO();
			dto.setCedula(users.get(i).getCedula());
			dto.setIdUsuario(users.get(i).getId_Usuario());
			dto.setNombre(users.get(i).getNombre());
			usuarios.add(dto);
		}
	    return usuarios;
	}
	
	@GetMapping("/prestaciones")
	@ResponseBody
	public List<PrestacionDTO> listarPrestaciones() {
	    return prestacionService.listPrestacion()
	            .stream()
	            .map(PrestacionDTO::new)
	            .toList();
	}
	
	@GetMapping("/afp/buscar")
	@ResponseBody
	public ResponseEntity<List<Map<String, Object>>> buscarAfp(@RequestParam String q) {
	    List<Afp> resultados = afpService.buscarPorNombre(q); // LIKE %q%
	    List<Map<String, Object>> respuesta = resultados.stream().map(a -> {
	        Map<String, Object> m = new HashMap<>();
	        m.put("id",   a.getId_Afp());
	        m.put("text", a.getNombre());
	        return m;
	    }).collect(Collectors.toList());
	    return ResponseEntity.ok(respuesta);
	}
	
	@PostMapping("/afp/crear-rapido")
	public ResponseEntity<Map<String, Object>> crearRapido(@RequestBody Map<String, String> body) {
	    String nombre = body.get("nombre");
	    if (nombre == null || nombre.isBlank())
	        return ResponseEntity.badRequest().build();

	    Afp nueva = new Afp();
	    nueva.setNombre(nombre);
	    nueva.setAfp(false);   // marcado como remitente genérico
	    afpService.save(nueva);

	    Map<String, Object> res = new HashMap<>();
	    res.put("id",   nueva.getId_Afp());
	    res.put("text", nueva.getNombre());
	    return ResponseEntity.ok(res);
	}
	



}
