package pe.com.casazapatillas.restcontroller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.com.casazapatillas.dto.DetalleVentaDTO;
import pe.com.casazapatillas.dto.VentaDTO;
import pe.com.casazapatillas.restcontroller.generic.GenericoRestController;
import pe.com.casazapatillas.service.DetalleVentaService;
import pe.com.casazapatillas.service.VentaService;
import pe.com.casazapatillas.service.generic.GenericoService;

@RestController
@RequestMapping("/api/venta")
public class VentaRestController extends GenericoRestController<VentaDTO> {

	private final VentaService servicio;
	private final DetalleVentaService detalleService;

	public VentaRestController(VentaService servicio, DetalleVentaService detalleService) {
		this.servicio = servicio;
		this.detalleService = detalleService;
	}

	@Override
	protected GenericoService<VentaDTO> getServicio() {
		return servicio;
	}

	@GetMapping("/detalle/{id}")
	public ResponseEntity<List<DetalleVentaDTO>> findDetalle(@PathVariable Long id) {
		return ResponseEntity.ok(detalleService.findByVentaNumero(id));
	}
}