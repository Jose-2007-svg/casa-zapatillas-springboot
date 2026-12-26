package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.ProveedorDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.ProveedorService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/proveedor")
public class ProveedorRestController extends GenericoRestController<ProveedorDTO> {
	private final ProveedorService servicio;

	public ProveedorRestController(ProveedorService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<ProveedorDTO> getServicio() {
		return servicio;
	}
}