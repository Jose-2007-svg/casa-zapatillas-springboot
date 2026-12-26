package pe.com.casazapatillas.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class GenerarEncriptacion {
	private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	public static String encriptar(String texto) {
		return passwordEncoder.encode(texto);
	}

	public static boolean validar(String texto, String textoEncriptado) {
		return passwordEncoder.matches(texto, textoEncriptado);
	}
}