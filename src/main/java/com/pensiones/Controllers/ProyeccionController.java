package com.pensiones.Controllers;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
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

import com.pensiones.DTO.ProyeccionDTO;
import com.pensiones.Entity.Proyeccion;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Entity.Comunicacion;
import com.pensiones.Service.ComunicacionService;
import com.pensiones.Service.ProyeccionService;
import com.pensiones.Service.SolicitudService;

import jakarta.validation.Valid;

@Controller
@RequestMapping
public class ProyeccionController {

	
	@Autowired
	private ProyeccionService proyeccionService;
	
	@Autowired
	private ComunicacionService comunicacionService;
	
	@Autowired
	private SolicitudService solicitudService;
	
	@PreAuthorize("hasAuthority('PANEL_PROYECCIONES')")
	@GetMapping("/boardproyeccion")
	public String home(Model model) {
	
	return "boardproyeccion";
	}
	@PreAuthorize("hasAuthority('LISTAR_PROYECCIONES')")
	@GetMapping("/api/proyecciones")
	@ResponseBody
    public List<ProyeccionDTO> listarTodas() {
        List<Proyeccion> lista = proyeccionService.proyeccionesnoenviadas();
        List<ProyeccionDTO> dtos = lista.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return dtos;
    }
	@PreAuthorize("hasAuthority('LISTAR_PROYECCIONES')")
	@GetMapping("/api/proyecciones/{id}")
	@ResponseBody
    public ProyeccionDTO obtenerPorId(@PathVariable("id") Long id) {
        Proyeccion p = proyeccionService.findOne(id);
        return toDto(p);
    }
	/* ---------------------------
    POST /api/proyecciones
    --------------------------- */
	 @PreAuthorize("hasAuthority('CREAR_PROYECCIONES')")
	 @PostMapping
	 public ResponseEntity<?> crear(@Valid @RequestBody ProyeccionDTO request) {
	     Proyeccion ent = toEntity(request);
	     // El servicio se encarga de persistir y asociar Solicitud si request.solicitudId != null
	     proyeccionService.save(ent);
	     return ResponseEntity.ok("Guardado");
	 }
	 @PreAuthorize("hasAuthority('EDITAR_PROYECCION')")
	 @PutMapping("/api/proyecciones/{id}")
	 public ResponseEntity<?> update(
	         @PathVariable Long id,
	         @RequestBody ProyeccionDTO cambios) {

	     Proyeccion entity = proyeccionService.findOne(id);
	     Solicitud s = entity.getSolicitud();
	     
	     if (entity == null) {
	         return ResponseEntity.notFound().build();
	     }

	     // ---- STRINGS ----
	     if (cambios.getChecklistfirmas() != null)
	         entity.setChecklistfirmas(cambios.getChecklistfirmas());

	     if (cambios.getNumero_resolucion() != null)
	         entity.setNumero_resolucion(cambios.getNumero_resolucion());

	     if (cambios.getTipo_resolucion() != null)
	         entity.setTipo_resolucion(cambios.getTipo_resolucion());

	     // ---- FECHAS ---- (solo convertir si NO son null)
	     if (cambios.getFechaAprobacion() != null)
	         entity.setFecha_aprobacion(Date.valueOf(cambios.getFechaAprobacion()));

	     if (cambios.getFechafirmasdireccion() != null)
	         entity.setFechafirmasdireccion(Date.valueOf(cambios.getFechafirmasdireccion()));

	     if (cambios.getFechafirmashacienda() != null)
	         entity.setFechafirmahacienda(Date.valueOf(cambios.getFechafirmashacienda()));

	     if (cambios.getFecha_resolucion() != null)
	         entity.setFecha_resolucion(Date.valueOf(cambios.getFecha_resolucion()));

	     if (cambios.getFecha_acto_administrativo() != null)
	         entity.setFecha_acto_administrativo(Date.valueOf(cambios.getFecha_acto_administrativo()));

	     if (cambios.getFecha_capitalizacion() != null)
	         entity.setFecha_capitalizacion(Date.valueOf(cambios.getFecha_capitalizacion()));

	     if (cambios.getFecha_actualizacion() != null)
	         entity.setFecha_actualizacion(Date.valueOf(cambios.getFecha_actualizacion()));

	     if (cambios.getFecha_drive() != null)
	         entity.setFecha_drive(Date.valueOf(cambios.getFecha_drive()));

	     // ---- NÚMEROS ----
	     if (cambios.getValor_resolucion() != null) {
	    	    entity.setValor_resolucion(cambios.getValor_resolucion());
	    	    entity.setValor_capitalizacion(cambios.getValor_resolucion());
	    	    s.setValor_actualizacion(cambios.getValor_resolucion());
	    	    // usar valor_capitalizacion solo si viene, si no usar valor_resolucion
	    	    s.setValor_capitalizacion(
	    	        cambios.getValor_capitalizacion() != null
	    	            ? cambios.getValor_capitalizacion()
	    	            : cambios.getValor_resolucion()
	    	    );
	    	}
	     if (cambios.getEstado() != null) {
	    	    entity.setEstado(cambios.getEstado());
	    	}
	     s.setEstado("En proyeccion");
	     // ---- BOOLEANOS ----
	     if(cambios.getReporte_plataforma()!=null) {
	    	 entity.setReporte_plataforma(cambios.getReporte_plataforma());
		     
	     }
	     if(cambios.getActo_administrativo()!=null) {
	    	 entity.setActo_administrativo(cambios.getActo_administrativo());
			    
	     }
	      entity.setExpediente(cambios.getExpediente());

	     // ---- GUARDAR ----
	     proyeccionService.save(entity);
	     solicitudService.save(s);
	     return ResponseEntity.ok("Actualizado");
	 }
	 @PreAuthorize("hasAuthority('ENVIAR_PROYECCION')")
	 @PutMapping("/api/proyecciones/{id}/enviar")
	 public ResponseEntity<?> enviarproyeccion(@PathVariable Long id){
		 Proyeccion p = proyeccionService.findOne(id);
		 p.setEnviado(true);
		 proyeccionService.save(p);
		 return ResponseEntity.ok("Enviado");
	 }
	 @PreAuthorize("hasAuthority('VER_PROYECCIONES_PENDIENTES')")
	 @GetMapping("/proyecciones/pendientes")
		@ResponseBody
	    public List<ProyeccionDTO> listarpendientes() {
	        List<Proyeccion> lista = proyeccionService.proyeccionessinaprobar();
	        List<ProyeccionDTO> dtos = lista.stream()
	                .map(this::toDto)
	                .collect(Collectors.toList());
	        return dtos;
	    }
	 @PreAuthorize("hasAuthority('FIRMAR_PROYECCION')")
	 @PutMapping("/proyeccion/firmar/{id}")
	 public ResponseEntity<?> firmarproyeccion(@PathVariable Long id){
		 Proyeccion p = proyeccionService.findOne(id);
		 
		 LocalDate now = LocalDate.now();
		 p.setFecha_aprobacion(Date.valueOf(now));
		 p.setEnviado(true);
		 
		 proyeccionService.save(p);
		 return ResponseEntity.ok("Aprobado");
	 }
	 @PreAuthorize("hasAuthority('FIRMA_HACIENDA')")
	 @PutMapping("/proyeccion/hacienda/{id}")
	 public ResponseEntity<?> actualizarFirmaHacienda(
	         @PathVariable Long id,
	         @RequestBody Map<String, String> body
	 ) {
	     try {
	         Proyeccion p = proyeccionService.findOne(id);
	         


	         // Parsear fecha del body
	         String fechaStr = body.get("fecha");
	         if (fechaStr == null) {
	             return ResponseEntity.badRequest().body("La fecha es obligatoria");
	         }

	         Date fecha = Date.valueOf(fechaStr); // formato yyyy-MM-dd
	         p.setFechafirmahacienda(fecha);

	         proyeccionService.save(p);

	         return ResponseEntity.ok("Fecha de firma de Hacienda actualizada correctamente");

	     } catch (Exception e) {
	         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                 .body("Error al registrar la firma de Hacienda: " + e.getMessage());
	     }
	 }
	// ============================================================
	//  PARCHES AL ProyeccionController
	//  Aplica estos cambios sobre tu controller existente
	// ============================================================


	// ---------------------------------------------------------------
	// 1. AGREGAR al DTO  (ProyeccionDTO.java)
//	    Ya tienes numeroRadicado y fechaComunicacion — OK ✅
//	    Verifica que fecha_reporte_plataforma también esté — ya está ✅
//	    Solo falta mapear fecha_reporte_plataforma en toDto() y toEntity()
	// ---------------------------------------------------------------

	// En toDto() — agregar:
	//   dto.setFecha_reporte_plataforma(toLocalDate(p.getFecha_reporte_plataforma()));
	//   dto.setNumeroRadicado(...)   ← viene de Comunicacion, ver punto 3

	// En toEntity() — agregar:
	//   p.setFecha_reporte_plataforma(toDate(dto.getFecha_reporte_plataforma()));


	// ---------------------------------------------------------------
	// 2. REEMPLAZAR el método actualizarAprobado completo
	// ---------------------------------------------------------------

	 @PreAuthorize("hasAuthority('APROBAR_PROYECCION')")
	 @PostMapping("/api/proyecciones/{id}/aprobado")
	 public ResponseEntity<Void> actualizarAprobado(
	         @PathVariable Long id,
	         @RequestBody ProyeccionDTO dto
	 ) {
	     Proyeccion proyeccion = proyeccionService.findOne(id);
	     if (proyeccion == null) return ResponseEntity.notFound().build();

	     // --- Proyección ---
	     if (dto.getEstado() != null)
	         proyeccion.setEstado(dto.getEstado());

	     if (dto.getNumero_resolucion() != null)
	         proyeccion.setNumero_resolucion(dto.getNumero_resolucion());

	     if (dto.getValor_resolucion() != null)
	         proyeccion.setValor_resolucion(dto.getValor_resolucion());

	     if (dto.getFecha_resolucion() != null)
	         proyeccion.setFecha_resolucion(Date.valueOf(dto.getFecha_resolucion()));

	     if (dto.getFecha_reporte_plataforma() != null)
	         proyeccion.setFecha_reporte_plataforma(Date.valueOf(dto.getFecha_reporte_plataforma()));

	     proyeccionService.save(proyeccion);

	     // --- Comunicación (solo si viene fecha) ---
	     if (dto.getFechaComunicacion() != null) {
	         LocalDateTime now = LocalDateTime.now();
	         Comunicacion comunicacion = comunicacionService.lastCbyProyeccion(id);

	         if (comunicacion == null) {
	             comunicacion = new Comunicacion();
	             comunicacion.setProyeccion(proyeccion);
	             comunicacion.setSolicitud(proyeccion.getSolicitud());
	             comunicacion.setFecha_creacion(Timestamp.valueOf(now));
	         }

	         comunicacion.setFecha_actualizacion(Timestamp.valueOf(now));
	         comunicacion.setFecha_comunicacion(Date.valueOf(dto.getFechaComunicacion()));
	         comunicacion.setReporte("Editado");

	         if (dto.getFecha_resolucion() != null)
	             comunicacion.setFecha_resolucion(Date.valueOf(dto.getFecha_resolucion()));

	         if (dto.getNumero_resolucion() != null)
	             comunicacion.setNumero_resolucion(dto.getNumero_resolucion());

	         if (dto.getValor_resolucion() != null)
	             comunicacion.setValor(dto.getValor_resolucion());
	         if(dto.getNumeroRadicadoComunicacion()!=null) {
	        	 comunicacion.setNumero_radicado(dto.getNumeroRadicadoComunicacion());  // ✅
	         }

	         comunicacionService.save(comunicacion);
	     }

	     return ResponseEntity.ok().build();
	 }
	// DIRECCION firma primero
	 @PreAuthorize("hasAuthority('FIRMAR_PROYECCION')")
	 @PutMapping("/proyeccion/firmar/direccion/{id}")
	 public ResponseEntity<?> firmarDireccion(@PathVariable Long id) {
	     Proyeccion p = proyeccionService.findOne(id);
	     if (p == null) return ResponseEntity.notFound().build();
	     p.setFechafirmasdireccion(Date.valueOf(LocalDate.now()));
	     proyeccionService.save(p);
	     return ResponseEntity.ok("Firmado por Dirección");
	 }

	 // JURIDICA firma segundo (requiere que Dirección ya haya firmado)
	 @PreAuthorize("hasAuthority('FIRMAR_PROYECCION')")
	 @PutMapping("/proyeccion/firmar/juridica/{id}")
	 public ResponseEntity<?> firmarJuridica(@PathVariable Long id) {
	     Proyeccion p = proyeccionService.findOne(id);
	     if (p == null) return ResponseEntity.notFound().build();
	     if (p.getFechafirmasdireccion() == null)
	         return ResponseEntity.badRequest().body("Dirección aún no ha firmado");
	     p.setFechafirmajuridica(Date.valueOf(LocalDate.now()));
	     proyeccionService.save(p);
	     return ResponseEntity.ok("Firmado por Jurídica");
	 }

	 // TECNICA firma tercero
	 @PreAuthorize("hasAuthority('FIRMAR_PROYECCION')")
	 @PutMapping("/proyeccion/firmar/tecnica/{id}")
	 public ResponseEntity<?> firmarTecnica(@PathVariable Long id) {
	     Proyeccion p = proyeccionService.findOne(id);
	     if (p == null) return ResponseEntity.notFound().build();
	     if (p.getFechafirmajuridica() == null)
	         return ResponseEntity.badRequest().body("Jurídica aún no ha firmado");
	     p.setFechafirmatecnica(Date.valueOf(LocalDate.now()));
	     proyeccionService.save(p);
	     return ResponseEntity.ok("Firmado por Técnica");
	 }

	 // COORDINACION firma último — al firmar mueve a Aprobados
	 @PreAuthorize("hasAuthority('FIRMAR_PROYECCION')")
	 @PutMapping("/proyeccion/firmar/coordinacion/{id}")
	 public ResponseEntity<?> firmarCoordinacion(@PathVariable Long id) {
	     Proyeccion p = proyeccionService.findOne(id);
	     if (p == null) return ResponseEntity.notFound().build();
	     if (p.getFechafirmatecnica() == null)
	         return ResponseEntity.badRequest().body("Técnica aún no ha firmado");

	     p.setFechafirmacoordinacion(Date.valueOf(LocalDate.now()));
	     // Al completar las 4 firmas → pasa a Aprobados
	     p.setFecha_aprobacion(Date.valueOf(LocalDate.now()));
	     p.setEnviado(true);  // o el flag que uses para "aprobado"
	     proyeccionService.save(p);
	     return ResponseEntity.ok("Aprobado");
	 }

	// ---------------------------------------------------------------
	// 3. EN toDto() — mapear numeroRadicado desde Comunicacion
//	    Reemplaza o complementa el bloque existente de toDto()
	// ---------------------------------------------------------------

	// Añadir al final de toDto(), antes del return dto:
	/*
	    Comunicacion ultimaCom = comunicacionService.lastCbyProyeccion(p.getId_Proyeccion());
	    if (ultimaCom != null) {
	        dto.setNumeroRadicado(ultimaCom.getNumeroRadicado());
	        dto.setFechaComunicacion(toLocalDate(ultimaCom.getFecha_comunicacion()));
	    }
	*/


	// ---------------------------------------------------------------
	// 4. ENDPOINT DE SESIÓN — para que el frontend lea el rol
//	    Agregar en cualquier controller (o en uno de seguridad)
	// ---------------------------------------------------------------

	 @GetMapping("/api/sesion")
	 @ResponseBody
	 public ResponseEntity<Map<String, Object>> sesionActual(Authentication authentication) {

	     if (authentication == null || !authentication.isAuthenticated()) {
	         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	     }

	     List<String> roles = authentication.getAuthorities().stream()
	             .map(GrantedAuthority::getAuthority)
	             .map(a -> a.replace("ROLE_", "").toUpperCase().replace("_", ""))
	             .toList();

	     Map<String, Object> resp = new HashMap<>();
	     resp.put("roles", roles);
	     resp.put("nombre", authentication.getName());

	     return ResponseEntity.ok(resp);
	 }
	 @PreAuthorize("hasAuthority('LISTAR_PROYECCIONES_APROBADAS')")
	 @GetMapping("api/proyecciones/aprobados")
		@ResponseBody
	    public List<ProyeccionDTO> listaraprobados() {
	        List<Proyeccion> lista = proyeccionService.proyeccionesaprobadas();
	        List<ProyeccionDTO> dtos = lista.stream()
	                .map(this::toDto)
	                .collect(Collectors.toList());
	        return dtos;
	    }


	    /* ---------------------------
	       MÉTODOS AUXILIARES
	    --------------------------- */

	    private LocalDate toLocalDate(Date date) {
	        return date != null ? date.toLocalDate() : null;
	    }

	    private Date toDate(LocalDate localDate) {
	        return localDate != null ? Date.valueOf(localDate) : null;
	    }


	    /* ---------------------------
	       toDto
	    --------------------------- */
	    private ProyeccionDTO toDto(Proyeccion p) {
	        ProyeccionDTO dto = new ProyeccionDTO();

	        dto.setId(p.getId_Proyeccion());
	        dto.setChecklistfirmas(p.getChecklistfirmas());
	        dto.setFechaAprobacion(toLocalDate(p.getFecha_aprobacion()));
	        dto.setFechafirmasdireccion(toLocalDate(p.getFechafirmasdireccion()));
	        dto.setFechafirmashacienda(toLocalDate(p.getFechafirmahacienda()));
	        dto.setNumero_resolucion(p.getNumero_resolucion());
	        dto.setValor_resolucion(p.getValor_resolucion());
	        dto.setFecha_resolucion(toLocalDate(p.getFecha_resolucion()));
	        dto.setReporte_plataforma(p.isReporte_plataforma());
	        dto.setActo_administrativo(p.isActo_administrativo());
	        dto.setFecha_acto_administrativo(toLocalDate(p.getFecha_acto_administrativo()));
	        dto.setFecha_capitalizacion(toLocalDate(p.getFecha_capitalizacion()));
	        dto.setValor_capitalizacion(p.getValor_capitalizacion());
	        dto.setExpediente(p.isExpediente());
	        dto.setTipo_resolucion(p.getTipo_resolucion());
	        dto.setFecha_actualizacion(toLocalDate(p.getFecha_actualizacion()));
	        dto.setFecha_drive(toLocalDate(p.getFecha_drive()));
	        dto.setEstado(p.getEstado());
	        dto.setNombrePersona(p.getSolicitud().getPersona().getPrimerNombre()+" "+p.getSolicitud().getPersona().getPrimerApellido());
	        dto.setNumeroDocumento(p.getSolicitud().getPersona().getNumeroDocumento());
	        dto.setAfp(p.getSolicitud().getAfp().getNombre());
	        dto.setFechafirmajuridica(p.getFechafirmajuridica() != null 
	        	    ? p.getFechafirmajuridica().toLocalDate() : null);

	        	dto.setFechafirmatecnica(p.getFechafirmatecnica() != null 
	        	    ? p.getFechafirmatecnica().toLocalDate() : null);

	        	dto.setFechafirmacoordinacion(p.getFechafirmacoordinacion() != null 
	        	    ? p.getFechafirmacoordinacion().toLocalDate() : null);
	        if(p.getFecha_reporte_plataforma()!=null) {
	        	dto.setFecha_reporte_plataforma(p.getFecha_reporte_plataforma().toLocalDate());
		        
	        }
	        if (p.getSolicitud() != null) {
	            dto.setSolicitudId(p.getSolicitud().getId_Solicitud());
	        }
	        Comunicacion ultimaCom = comunicacionService.lastCbyProyeccion(p.getId_Proyeccion());
	        if (ultimaCom != null) {
	            dto.setFechaComunicacion(toLocalDate(ultimaCom.getFecha_comunicacion()));
	            dto.setNumero_resolucion(ultimaCom.getNumero_resolucion()); // si quieres que la card muestre el de la comunicación
	            dto.setNumeroRadicadoComunicacion(ultimaCom.getNumero_radicado());
	        }
	        
	        dto.setSolicitudId(p.getSolicitud().getId_Solicitud());
	        dto.setRedimido(p.getSolicitud().isRedimido());
	        dto.setAnulado(p.getSolicitud().isAnulado());
	        dto.setEstadoSolicitud(p.getSolicitud().getEstado());


	        return dto;
	    }

	    

	    /* ---------------------------
	       toEntity
	    --------------------------- */
	    private Proyeccion toEntity(ProyeccionDTO dto) {
	        Proyeccion p = new Proyeccion();

	        if (dto.getId() != null) 
	            p.setId_Proyeccion(dto.getId());

	        p.setChecklistfirmas(dto.getChecklistfirmas());
	        p.setFecha_aprobacion(toDate(dto.getFechaAprobacion()));
	        p.setFechafirmasdireccion(toDate(dto.getFechafirmasdireccion()));
	        p.setFechafirmahacienda(toDate(dto.getFechafirmashacienda()));
	        p.setNumero_resolucion(dto.getNumero_resolucion());
	        p.setValor_resolucion(dto.getValor_resolucion() == null ? 0.0 : dto.getValor_resolucion());
	        p.setFecha_resolucion(toDate(dto.getFecha_resolucion()));
	        p.setReporte_plataforma(dto.getReporte_plataforma() == null ? false : dto.getReporte_plataforma());
	        p.setActo_administrativo(dto.getActo_administrativo() == null ? false : dto.getActo_administrativo());
	        p.setFecha_acto_administrativo(toDate(dto.getFecha_acto_administrativo()));
	        p.setFecha_capitalizacion(toDate(dto.getFecha_capitalizacion()));
	        p.setValor_capitalizacion(dto.getValor_capitalizacion() == null ? 0.0 : dto.getValor_capitalizacion());
	        p.setExpediente(dto.getExpediente() == null ? false : dto.getExpediente());
	        p.setTipo_resolucion(dto.getTipo_resolucion());
	        p.setFecha_actualizacion(toDate(dto.getFecha_actualizacion()));
	        p.setFecha_drive(toDate(dto.getFecha_drive()));
	        p.setEstado(dto.getEstado() == null ? "" : dto.getEstado());
	        
	        
	        // La asociación con Solicitud debe hacerse en el servicio usando solicitudId
	        return p;
	    }
}
