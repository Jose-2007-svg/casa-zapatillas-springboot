package pe.com.casazapatillas.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pe.com.casazapatillas.dto.CompraDTO;
import pe.com.casazapatillas.dto.DetalleCompraDTO;
import pe.com.casazapatillas.dto.EmpleadoDTO;
import pe.com.casazapatillas.dto.ProveedorDTO;
import pe.com.casazapatillas.dto.ZapatillaDTO;
import pe.com.casazapatillas.security.EmpleadoUserDetails;
import pe.com.casazapatillas.service.CompraService;
import pe.com.casazapatillas.service.DetalleCompraService;
import pe.com.casazapatillas.service.ProveedorService;
import pe.com.casazapatillas.service.ZapatillaService;

@Controller
@RequestMapping("/compra")
public class CompraController {

	private final CompraService compraService;
	private final DetalleCompraService detalleCompraService;
	private final ProveedorService proveedorService;
	private final ZapatillaService zapatillaService;

	public CompraController(CompraService compraService, DetalleCompraService detalleCompraService,
			ProveedorService proveedorService, ZapatillaService zapatillaService) {
		this.compraService = compraService;
		this.detalleCompraService = detalleCompraService;
		this.proveedorService = proveedorService;
		this.zapatillaService = zapatillaService;
	}

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", compraService.findAllCustom());
		return "compra/listar_compra";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", compraService.findAll());
		return "compra/habilitar_compra";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo,
			@AuthenticationPrincipal EmpleadoUserDetails empleado) {
		modelo.addAttribute("proveedores", proveedorService.findAllCustom());
		modelo.addAttribute("zapatillas", zapatillaService.findAllCustom());
		modelo.addAttribute("nombrecompleto", empleado.getNombrecompleto());
		modelo.addAttribute("codigo", empleado.getCodigo());
		return "compra/registrar_compra";
	}

	@PostMapping("/registrar")
	public String registrar(
			@RequestParam("proveedorId") Long proveedorId,
			@RequestParam("zapatillaId") List<Long> zapatillaIds,
			@RequestParam("cantidad") List<Integer> cantidades,
			@RequestParam("precio") List<Double> precios,
			@AuthenticationPrincipal EmpleadoUserDetails empleadoLogueado) {

		ProveedorDTO proveedor = new ProveedorDTO();
		proveedor.setCodigo(proveedorId);

		EmpleadoDTO empleado = new EmpleadoDTO();
		empleado.setCodigo(empleadoLogueado.getCodigo());

		CompraDTO compra = new CompraDTO();
		compra.setFecha(LocalDateTime.now());
		compra.setEstado(true);
		compra.setProveedor(proveedor);
		compra.setEmpleado(empleado);

		CompraDTO compraGuardada = compraService.add(compra);

		for (int i = 0; i < zapatillaIds.size(); i++) {
			ZapatillaDTO zap = new ZapatillaDTO();
			zap.setCodigo(zapatillaIds.get(i));

			DetalleCompraDTO det = new DetalleCompraDTO();
			det.setCompra(compraGuardada);
			det.setZapatilla(zap);
			det.setCantidad(cantidades.get(i));
			det.setPrecio(precios.get(i));

			detalleCompraService.add(det);
		}

		return "redirect:/compra/mostrar";
	}

	@GetMapping("/detalle/{id}")
	public String verDetalle(@PathVariable("id") Long id, Model modelo) {
		CompraDTO compra = compraService.findById(id);
		List<DetalleCompraDTO> detalles = detalleCompraService.findByCompraNumero(id);
		double total = detalles.stream().mapToDouble(d -> d.getPrecio() * d.getCantidad()).sum();
		modelo.addAttribute("compra", compra);
		modelo.addAttribute("detalles", detalles);
		modelo.addAttribute("total", total);
		return "compra/detalle_compra";
	}

	@GetMapping("/detalle-json/{id}")
	@ResponseBody
	public Map<String, Object> obtenerDetalleJson(@PathVariable("id") Long id) {
		CompraDTO compra = compraService.findById(id);
		List<DetalleCompraDTO> detalles = detalleCompraService.findByCompraNumero(id);
		double subtotal = detalles.stream().mapToDouble(d -> d.getPrecio() * d.getCantidad()).sum();
		double igv = subtotal * 0.18;
		double total = subtotal + igv;

		Map<String, Object> resp = new HashMap<>();
		resp.put("numero", compra.getNumero());
		resp.put("fecha", compra.getFecha() != null
				? compra.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
				: "");
		resp.put("empleado", compra.getEmpleado() != null
				? compra.getEmpleado().getNombre() + " " + compra.getEmpleado().getApellidoPaterno() + " " + compra.getEmpleado().getApellidoMaterno()
				: "");
		resp.put("proveedor", compra.getProveedor() != null ? compra.getProveedor().getRazonSocial() : "");
		resp.put("direccion", compra.getProveedor() != null ? compra.getProveedor().getDireccion() : "");
		resp.put("telefono", compra.getProveedor() != null ? compra.getProveedor().getTelefono() : "");
		resp.put("detalles", detalles);
		resp.put("subtotal", subtotal);
		resp.put("igv", igv);
		resp.put("total", total);
		return resp;
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		compraService.delete(id);
		return "redirect:/compra/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		compraService.enable(id);
		return "redirect:/compra/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		compraService.delete(id);
		return "redirect:/compra/habilitar";
	}
}