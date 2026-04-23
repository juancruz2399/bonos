package com.pensiones.Service;

import java.util.List;

import com.pensiones.DTO.AsignacionRolesDto;
import com.pensiones.DTO.LoginRequest;
import com.pensiones.DTO.LoginResponse;
import com.pensiones.DTO.RolAccesoDto;
import com.pensiones.DTO.UsuarioRolesDto;
import com.pensiones.Entity.Autoridad;

public interface AuthService {

	public LoginResponse login(LoginRequest request);
	
	public List<Autoridad> listAutoridades();
	public Autoridad findOne(Long id);
	public void save(Autoridad autoridad);
	public void delete(Long id);
	
	public List<UsuarioRolesDto> listarUsuariosConRoles();
	public List<RolAccesoDto> rolesPorUsuario(Long idUsuario);
	public void asignarRoles(AsignacionRolesDto dto);
}
