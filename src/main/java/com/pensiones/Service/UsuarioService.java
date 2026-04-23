package com.pensiones.Service;

import java.util.List;

import com.pensiones.DTO.CambioPasswordDto;
import com.pensiones.DTO.CrearUsuarioDto;
import com.pensiones.Entity.Usuario;

public interface UsuarioService {

	public List<Usuario> listUsuarios();
	public Usuario findOne(Long id);
	public void save(Usuario usuario);
	public void delete(Long id);
	
	public String crearUsuario(CrearUsuarioDto dto);
	public boolean existsByCedula(String cedula);
	
	public void cambiarPassword(CambioPasswordDto dto);
	
}
