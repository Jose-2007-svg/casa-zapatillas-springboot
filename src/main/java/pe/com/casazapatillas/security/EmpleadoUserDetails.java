package pe.com.casazapatillas.security;

import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class EmpleadoUserDetails extends User {

	private static final long serialVersionUID = 1L;
	private Long codigo;
	private String nombrecompleto;
	private String usuario;
	private String rol;

	public EmpleadoUserDetails(String username, String password,
			boolean enabled,
			Collection<? extends GrantedAuthority> authorities,
			Long codigo, String nombrecompleto, String rol) {
		super(username, password, enabled, true, true, true, authorities);
		this.codigo = codigo;
		this.nombrecompleto = nombrecompleto;
		this.usuario = username;
		this.rol = rol;
	}

	public Long getCodigo() {
		return codigo;
	}

	public String getNombrecompleto() {
		return nombrecompleto;
	}

	public String getUsuario() {
		return usuario;
	}

	public String getRol() {
		return rol;
	}
}