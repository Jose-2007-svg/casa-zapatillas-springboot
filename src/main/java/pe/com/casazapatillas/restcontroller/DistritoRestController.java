package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.DistritoDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.DistritoService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/distrito")
public class DistritoRestController extends GenericoRestController<DistritoDTO> {
	private final DistritoService servicio;

	public DistritoRestController(DistritoService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<DistritoDTO> getServicio() {
		return servicio;
	}
}