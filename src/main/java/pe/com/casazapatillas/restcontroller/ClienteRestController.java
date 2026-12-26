package pe.com.casazapatillas.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.ClienteDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.ClienteService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/cliente")
public class ClienteRestController extends GenericoRestController<ClienteDTO> {
	private final ClienteService servicio;

	public ClienteRestController(ClienteService servicio) {
		this.servicio = servicio;
	}

	@Override
	protected GenericoService<ClienteDTO> getServicio() {
		return servicio;
	}
}