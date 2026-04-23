package com.pensiones.Controllers;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.DTO.AsignacionRolesDto;
import com.pensiones.DTO.PermisoRolDto;
import com.pensiones.DTO.RolAccesoDto;
import com.pensiones.DTO.RolDto;
import com.pensiones.DTO.UsuarioRolesDto;
import com.pensiones.Entity.Autoridad;
import com.pensiones.Entity.Permiso;
import com.pensiones.Service.AuthService;
import com.pensiones.Service.PermisoService;



@Controller
@RequestMapping
public class ConfiguracionController {

	@Autowired
	private AuthService autoridadService;
	
	@Autowired
	private PermisoService permisoService;
	
	
	@GetMapping("/boardconfiguracion")
	public String configs(Model model) {
		
	
	return "boardconfiguracion";
	}
	
	@GetMapping("/error-403")
    public String error403() {
        return "error-403";
    }
	
	
	

	
	@PreAuthorize("hasAuthority('CONFIGURACION_USUARIOS_ROL')")
    @GetMapping("/usuarios/roles")
    @ResponseBody
    public List<UsuarioRolesDto> listarUsuarios() {
        return autoridadService.listarUsuariosConRoles();
    }

    // 🪟 Modal
	@PreAuthorize("hasAuthority('VER_ROLES_USUARIO')")
    @GetMapping("/usuario/{id}/roles")
    @ResponseBody
    public List<RolAccesoDto> rolesPorUsuario(@PathVariable Long id) {
        return autoridadService.rolesPorUsuario(id);
    }

    // 💾 Guardar
	@PreAuthorize("hasAuthority('CONFIGURACION_USUARIOS_ROL')")
    @PostMapping("/usuario/asignar-roles")
    @ResponseBody
    public ResponseEntity<Void> asignarRoles(@RequestBody AsignacionRolesDto dto) {
		autoridadService.asignarRoles(dto);
        return ResponseEntity.ok().build();
    }
	@PreAuthorize("hasAuthority('CONFIGURACION_PERMISOS')")
    @GetMapping("/roles/{idRol}/permisos")
    @ResponseBody
    public List<PermisoRolDto> listarPermisosPorRol(@PathVariable Long idRol) {

        Autoridad rol = autoridadService.findOne(idRol);
        Set<Permiso> permisosRol = rol.getPermisos();

        return permisoService.findAll().stream().map(p -> {
            PermisoRolDto dto = new PermisoRolDto();
            dto.setIdPermiso(p.getIdPermiso());
            dto.setCodigo(p.getCodigo());
            dto.setDescripcion(p.getDescripcion());
            dto.setAsignado(permisosRol.contains(p));
            return dto;
        }).collect(Collectors.toList());
    }

	@PreAuthorize("hasAuthority('CONFIGURACION_PERMISOS')")
    @PostMapping("/roles/{idRol}/permisos")
    @ResponseBody
    public ResponseEntity<?> actualizarPermisos(
            @PathVariable Long idRol,
            @RequestBody List<Long> permisosIds) {

        Autoridad rol = autoridadService.findOne(idRol);

        Set<Permiso> permisos = permisoService.findByIds(permisosIds);
        rol.setPermisos(permisos);

        autoridadService.save(rol);
        return ResponseEntity.ok("Permisos actualizados");
    }
	
	@PreAuthorize("hasAuthority('LISTAR_ROLES')")
    @GetMapping("/roles")
    @ResponseBody
    public List<RolDto> listarRoles() {

        return autoridadService.listAutoridades()
                .stream()
                .map(rol -> new RolDto(
                        rol.getId_Authority(),
                        rol.getAuthority()
                ))
                .collect(Collectors.toList());
    }
}
