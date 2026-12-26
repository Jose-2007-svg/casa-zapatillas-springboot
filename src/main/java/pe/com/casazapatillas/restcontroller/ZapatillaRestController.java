package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.ZapatillaDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.ZapatillaService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/zapatilla")
public class ZapatillaRestController extends GenericoRestController<ZapatillaDTO> {
	private final ZapatillaService servicio;

	public ZapatillaRestController(ZapatillaService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<ZapatillaDTO> getServicio() {
		return servicio;
	}
}