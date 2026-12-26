package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.TipoDocumentoDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.TipoDocumentoService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/tipodocumento")
public class TipoDocumentoRestController extends GenericoRestController<TipoDocumentoDTO> {
	private final TipoDocumentoService servicio;

	public TipoDocumentoRestController(TipoDocumentoService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<TipoDocumentoDTO> getServicio() {
		return servicio;
	}
}