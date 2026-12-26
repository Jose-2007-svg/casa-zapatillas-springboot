package pe.com.casazapatillas.config;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import pe.com.casazapatillas.security.EmpleadoUserDetails;

@ControllerAdvice
public class GlobalModelAdvice {

	@ModelAttribute("usuarioLogueado")
	public String usuarioLogueado(Authentication auth) {
		if (auth != null && auth.getPrincipal() instanceof EmpleadoUserDetails emp) {
			return emp.getNombrecompleto() + " (" + emp.getRol() + ")";
		}
		return (auth != null) ? auth.getName() : "Usuario";
	}
}