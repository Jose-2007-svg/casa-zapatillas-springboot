package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.TallaDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.TallaService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/talla")
public class TallaRestController extends GenericoRestController<TallaDTO> {
	private final TallaService servicio;

	public TallaRestController(TallaService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<TallaDTO> getServicio() {
		return servicio;
	}
}