package com.pensiones.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pensiones.DTO.CambioPasswordDto;
import com.pensiones.DTO.CrearUsuarioDto;
import com.pensiones.Dao.UsuarioDao;
import com.pensiones.Entity.Usuario;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class UsuarioImp implements UsuarioService{

	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private UsuarioDao usuarioDao;
	
	@Override
	public List<Usuario> listUsuarios() {
		// TODO Auto-generated method stub
		return usuarioDao.findAll();
	}

	@Override
	public Usuario findOne(Long id) {
		// TODO Auto-generated method stub
		return usuarioDao.findById(id).orElse(null);
	}

	@Override
	public void save(Usuario usuario) {
		// TODO Auto-generated method stub
		usuarioDao.save(usuario);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		usuarioDao.delete(findOne(id));
	}

	@Override
	public String crearUsuario(CrearUsuarioDto dto){

        if(usuarioDao.existsByCedula(dto.getCedula()))
            throw new RuntimeException("Cédula ya registrada");

        Usuario u = new Usuario();

        u.setNombre(dto.getNombre());
        u.setApellido(dto.getApellido());
        u.setCedula(dto.getCedula());
        u.setTipo_cargo_usuario(dto.getTipoCargoUsuario());
        u.setArea(dto.getArea());
        u.setEstado(true);
       
        // ⭐ contraseña temporal
        String tempPass = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0,10);

        u.setPassword(encoder.encode(tempPass));

        usuarioDao.save(u);

        return tempPass; // ← se devuelve al admin
    }

	@Override
	public boolean existsByCedula(String cedula) {
		// TODO Auto-generated method stub
		return usuarioDao.existsByCedula(cedula);
	}

	@Override
	public void cambiarPassword(CambioPasswordDto dto){

        Authentication auth =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        UserDetails details =
                (UserDetails) auth.getPrincipal();

        Optional<Usuario> usuario = usuarioDao.findByCedula(details.getUsername());
        if(usuario.get()!=null) {
        	// ✔ Validar password actual
            if(!encoder.matches(dto.getActual(), usuario.get().getPassword())){
                throw new RuntimeException("Contraseña actual incorrecta");
            }

            // ✔ Guardar nueva
            usuario.get().setPassword(
                    encoder.encode(dto.getNueva())
            );

            usuarioDao.save(usuario.get());
        }
        	
        
    }
	
	
	
	

}
