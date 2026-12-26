package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.RolDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.RolService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/rol")
public class RolRestController extends GenericoRestController<RolDTO> {
	private final RolService servicio;

	public RolRestController(RolService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<RolDTO> getServicio() {
		return servicio;
	}
}