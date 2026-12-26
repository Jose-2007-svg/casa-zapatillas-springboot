package pe.com.casazapatillas.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.LoginRequestDTO;
import pe.com.casazapatillas.dto.LoginResponseDTO;
import pe.com.casazapatillas.security.EmpleadoUserDetails;
import pe.com.casazapatillas.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public AuthRestController(AuthenticationManager authenticationManager, JwtService jwtService) {
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {
		if (request.getUsuario() == null || request.getUsuario().isBlank()
				|| request.getClave() == null || request.getClave().isBlank()) {
			return ResponseEntity.badRequest().body("El usuario y la contraseña son obligatorios");
		}
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.getUsuario(), request.getClave()));
			EmpleadoUserDetails usuario = (EmpleadoUserDetails) authentication.getPrincipal();
			String token = jwtService.generarToken(usuario);
			LoginResponseDTO respuesta = new LoginResponseDTO(
					token,
					"Bearer",
					usuario.getCodigo(),
					usuario.getUsuario(),
					usuario.getNombrecompleto(),
					usuario.getRol());
			return ResponseEntity.ok(respuesta);
		} catch (BadCredentialsException ex) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectos");
		}
	}
}