package pe.com.casazapatillas.restcontroller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.CompraDTO;
import pe.com.casazapatillas.dto.DetalleCompraDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.CompraService;
import pe.com.casazapatillas.service.DetalleCompraService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/compra")
public class CompraRestController extends GenericoRestController<CompraDTO> {

	private final CompraService servicio;
	private final DetalleCompraService detalleService;

	public CompraRestController(CompraService servicio, DetalleCompraService detalleService) {
		this.servicio = servicio;
		this.detalleService = detalleService;
	}

	@Override
	protected GenericoService<CompraDTO> getServicio() {
		return servicio;
	}

	@GetMapping("/detalle/{id}")
	public ResponseEntity<List<DetalleCompraDTO>> findDetalle(@PathVariable Long id) {
		return ResponseEntity.ok(detalleService.findByCompraNumero(id));
	}
}