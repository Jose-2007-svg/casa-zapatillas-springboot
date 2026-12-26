package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.EmpleadoDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.EmpleadoService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/empleado")
public class EmpleadoRestController extends GenericoRestController<EmpleadoDTO> {
	private final EmpleadoService servicio;

	public EmpleadoRestController(EmpleadoService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<EmpleadoDTO> getServicio() {
		return servicio;
	}
}