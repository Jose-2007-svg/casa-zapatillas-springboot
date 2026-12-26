package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.SexoDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.SexoService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/sexo")
public class SexoRestController extends GenericoRestController<SexoDTO> {
	private final SexoService servicio;

	public SexoRestController(SexoService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<SexoDTO> getServicio() {
		return servicio;
	}
}