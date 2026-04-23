package com.pensiones.Security;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.pensiones.Entity.Permiso;
import com.pensiones.Entity.Usuario;

public class UsuarioDetails implements UserDetails {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final Usuario usuario;
	private final Set<GrantedAuthority> authorities;

	public UsuarioDetails(Usuario usuario, Set<GrantedAuthority> authorities) {
        this.usuario = usuario;
        this.authorities = authorities;
    }

	@Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        Set<GrantedAuthority> authorities = new HashSet<>();

        usuario.getRoles().forEach(rol -> {

            // Rol
            authorities.add(new SimpleGrantedAuthority(rol.getAuthority()));

            // Permisos activos del rol
            rol.getPermisos().stream()
                .filter(Permiso::isEstado)
                .forEach(permiso ->
                    authorities.add(
                        new SimpleGrantedAuthority(permiso.getCodigo())
                    )
                );
        });

        return authorities;
    }

    @Override
    public String getPassword() {
        return usuario.getPassword();
    }

    @Override
    public String getUsername() {
        return usuario.getCedula(); // usas cédula como username
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return usuario.isEstado(); // tu campo boolean de estado
    }

    // getters para la entidad Usuario si necesitas más info
    public Usuario getUsuario() {
        return usuario;
    }
}
