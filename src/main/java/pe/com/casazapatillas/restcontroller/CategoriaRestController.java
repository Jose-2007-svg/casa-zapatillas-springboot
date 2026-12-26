package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.CategoriaDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.CategoriaService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/categoria")
public class CategoriaRestController extends GenericoRestController<CategoriaDTO> {
	private final CategoriaService servicio;

	public CategoriaRestController(CategoriaService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<CategoriaDTO> getServicio() {
		return servicio;
	}
}