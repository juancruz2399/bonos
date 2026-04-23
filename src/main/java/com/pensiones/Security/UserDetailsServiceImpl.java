package com.pensiones.Security;


import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.UsuarioDao;
import com.pensiones.Entity.Usuario;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioDao usuarioDao;

    @Override
    public UserDetails loadUserByUsername(String cedula) throws UsernameNotFoundException {

        // Buscar usuario por cédula
        Usuario usuario = usuarioDao.findByCedula(cedula)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // Convertir roles de Autoridad a GrantedAuthority de Spring Security
        Set<GrantedAuthority> authorities = usuario.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getAuthority().toUpperCase()))
                .collect(Collectors.toSet());

        // Devolver tu clase personalizada UsuarioDetails con los roles asignados
        return new UsuarioDetails(usuario, authorities);
    }
   
}
