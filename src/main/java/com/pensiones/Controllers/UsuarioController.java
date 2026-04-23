package com.pensiones.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.pensiones.DTO.CambioPasswordDto;
import com.pensiones.DTO.CrearUsuarioDto;
import com.pensiones.Service.UsuarioService;

@Controller
@RequestMapping
public class UsuarioController {

	
	@Autowired
	private UsuarioService usuarioService;
	
	@PreAuthorize("hasAuthority('CREAR_USUARIO')")
	@PostMapping("/api/admin/usuarios")
	public ResponseEntity<String> crear(
	        @RequestBody CrearUsuarioDto dto){

	    String tempPass = usuarioService.crearUsuario(dto);

	    return ResponseEntity.ok(tempPass);
	}
	@PreAuthorize("hasAuthority('ACTUALIZAR_CONTRASENA')")
	@PutMapping("/api/usuarios/cambiar-password")
	public ResponseEntity<?> cambiarPassword(
	        @RequestBody CambioPasswordDto dto){

		usuarioService.cambiarPassword(dto);

	    return ResponseEntity.ok("Contraseña actualizada");
	}


}
