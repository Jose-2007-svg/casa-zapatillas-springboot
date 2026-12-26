package pe.com.casazapatillas.security;

import java.util.Collections;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.entity.EmpleadoEntity;
import pe.com.casazapatillas.repository.EmpleadoRepository;

@Service
public class EmpleadoDetailsService implements UserDetailsService {

	private final EmpleadoRepository repositorio;

	public EmpleadoDetailsService(EmpleadoRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		EmpleadoEntity empleado = repositorio.findByUsuario(username)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

		String nombrecompleto = empleado.getNombre() + " " + empleado.getApellidoPaterno()
				+ " " + empleado.getApellidoMaterno();
		String rol = (empleado.getRol() != null && empleado.getRol().getNombre() != null)
				? empleado.getRol().getNombre()
				: "USER";

		return new EmpleadoUserDetails(
				empleado.getUsuario(),
				empleado.getClave(),
				empleado.isEstado(),
				Collections.singleton(() -> "ROLE_" + rol),
				empleado.getCodigo(),
				nombrecompleto,
				rol);
	}
}