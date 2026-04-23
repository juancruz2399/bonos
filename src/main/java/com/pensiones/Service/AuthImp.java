package com.pensiones.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.DTO.AsignacionRolesDto;
import com.pensiones.DTO.LoginRequest;
import com.pensiones.DTO.LoginResponse;
import com.pensiones.DTO.RolAccesoDto;
import com.pensiones.DTO.UsuarioRolesDto;
import com.pensiones.Dao.AutoridadDao;
import com.pensiones.Dao.UsuarioDao;
import com.pensiones.Entity.Autoridad;
import com.pensiones.Entity.Usuario;





@Service
public class AuthImp implements AuthService{

	@Autowired
	private AutoridadDao autoridadDao;
	
	@Autowired
	private UsuarioDao usuarioDao;
	


	@Override
	public List<Autoridad> listAutoridades() {
		// TODO Auto-generated method stub
		return (List<Autoridad>)autoridadDao.findAll();
	}

	@Override
	public Autoridad findOne(Long id) {
		// TODO Auto-generated method stub
		return autoridadDao.findById(id).orElse(null);
	}

	@Override
	public void save(Autoridad autoridad) {
		// TODO Auto-generated method stub
		autoridadDao.save(autoridad);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		autoridadDao.delete(findOne(id));
	}

	@Override
	public List<UsuarioRolesDto> listarUsuariosConRoles() {

        return StreamSupport.stream(usuarioDao.findAll().spliterator(), false)           
                .map(u -> new UsuarioRolesDto(
                        u.getId_Usuario(),
                        u.getNombre(),
                        u.getApellido(),
                        u.getCedula(),
                        u.getRoles()
                         .stream()
                         .map(Autoridad::getAuthority)
                         .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }


	@Override
	public List<RolAccesoDto> rolesPorUsuario(Long idUsuario) {

        Usuario usuario = usuarioDao.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Set<Long> rolesAsignados = usuario.getRoles()
                .stream()
                .map(Autoridad::getId_Authority)
                .collect(Collectors.toSet());

        return StreamSupport.stream(autoridadDao.findAll().spliterator(), false)
                .map(r -> new RolAccesoDto(
                        r.getId_Authority(),
                        r.getAuthority(),
                        rolesAsignados.contains(r.getId_Authority())
                ))
                .collect(Collectors.toList());
    }

	@Override
	public void asignarRoles(AsignacionRolesDto dto) {

        Usuario usuario = usuarioDao.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.getRoles().clear();

        dto.getRoles().stream()
                .filter(RolAccesoDto::isAsignado)
                .forEach(rDto -> {
                    Autoridad rol = autoridadDao.findById(rDto.getIdRol())
                            .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
                    usuario.getRoles().add(rol);
                });

        usuarioDao.save(usuario);
    }

	@Override
	public LoginResponse login(LoginRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

}
