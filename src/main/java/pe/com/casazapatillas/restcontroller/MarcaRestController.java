package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.MarcaDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.MarcaService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/marca")
public class MarcaRestController extends GenericoRestController<MarcaDTO> {
	private final MarcaService servicio;

	public MarcaRestController(MarcaService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<MarcaDTO> getServicio() {
		return servicio;
	}
}