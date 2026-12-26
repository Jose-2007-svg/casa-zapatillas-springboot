package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.ColorDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.ColorService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/color")
public class ColorRestController extends GenericoRestController<ColorDTO> {
	private final ColorService servicio;

	public ColorRestController(ColorService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<ColorDTO> getServicio() {
		return servicio;
	}
}