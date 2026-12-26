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
import pe.com.casazapatillas.dto.ClienteDTO;
import pe.com.casazapatillas.dto.DetalleVentaDTO;
import pe.com.casazapatillas.dto.EmpleadoDTO;
import pe.com.casazapatillas.dto.VentaDTO;
import pe.com.casazapatillas.dto.ZapatillaDTO;
import pe.com.casazapatillas.security.EmpleadoUserDetails;
import pe.com.casazapatillas.service.ClienteService;
import pe.com.casazapatillas.service.DetalleVentaService;
import pe.com.casazapatillas.service.VentaService;
import pe.com.casazapatillas.service.ZapatillaService;

@Controller
@RequestMapping("/venta")
public class VentaController {

	private final VentaService ventaService;
	private final DetalleVentaService detalleVentaService;
	private final ClienteService clienteService;
	private final ZapatillaService zapatillaService;

	public VentaController(VentaService ventaService, DetalleVentaService detalleVentaService,
			ClienteService clienteService, ZapatillaService zapatillaService) {
		this.ventaService = ventaService;
		this.detalleVentaService = detalleVentaService;
		this.clienteService = clienteService;
		this.zapatillaService = zapatillaService;
	}

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", ventaService.findAllCustom());
		return "venta/listar_venta";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", ventaService.findAll());
		return "venta/habilitar_venta";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo,
			@AuthenticationPrincipal EmpleadoUserDetails empleado) {
		modelo.addAttribute("clientes", clienteService.findAllCustom());
		modelo.addAttribute("zapatillas", zapatillaService.findAllCustom());
		modelo.addAttribute("nombrecompleto", empleado.getNombrecompleto());
		modelo.addAttribute("codigo", empleado.getCodigo());
		return "venta/registrar_venta";
	}

	@PostMapping("/registrar")
	public String registrar(
			@RequestParam("clienteId") Long clienteId,
			@RequestParam("zapatillaId") List<Long> zapatillaIds,
			@RequestParam("cantidad") List<Integer> cantidades,
			@RequestParam("precio") List<Double> precios,
			@AuthenticationPrincipal EmpleadoUserDetails empleadoLogueado) {

		ClienteDTO cliente = new ClienteDTO();
		cliente.setCodigo(clienteId);

		EmpleadoDTO empleado = new EmpleadoDTO();
		empleado.setCodigo(empleadoLogueado.getCodigo());

		VentaDTO venta = new VentaDTO();
		venta.setFecha(LocalDateTime.now());
		venta.setEstado(true);
		venta.setCliente(cliente);
		venta.setEmpleado(empleado);

		VentaDTO ventaGuardada = ventaService.add(venta);

		for (int i = 0; i < zapatillaIds.size(); i++) {
			ZapatillaDTO zap = new ZapatillaDTO();
			zap.setCodigo(zapatillaIds.get(i));

			DetalleVentaDTO det = new DetalleVentaDTO();
			det.setVenta(ventaGuardada);
			det.setZapatilla(zap);
			det.setCantidad(cantidades.get(i));
			det.setPrecio(precios.get(i));

			detalleVentaService.add(det);
		}

		return "redirect:/venta/mostrar";
	}

	@GetMapping("/detalle/{id}")
	public String verDetalle(@PathVariable("id") Long id, Model modelo) {
		VentaDTO venta = ventaService.findById(id);
		List<DetalleVentaDTO> detalles = detalleVentaService.findByVentaNumero(id);
		double total = detalles.stream().mapToDouble(d -> d.getPrecio() * d.getCantidad()).sum();
		modelo.addAttribute("venta", venta);
		modelo.addAttribute("detalles", detalles);
		modelo.addAttribute("total", total);
		return "venta/detalle_venta";
	}

	@GetMapping("/detalle-json/{id}")
	@ResponseBody
	public Map<String, Object> obtenerDetalleJson(@PathVariable("id") Long id) {
		VentaDTO venta = ventaService.findById(id);
		List<DetalleVentaDTO> detalles = detalleVentaService.findByVentaNumero(id);
		double subtotal = detalles.stream().mapToDouble(d -> d.getPrecio() * d.getCantidad()).sum();
		double igv = subtotal * 0.18;
		double total = subtotal + igv;

		Map<String, Object> resp = new HashMap<>();
		resp.put("numero", venta.getNumero());
		resp.put("fecha", venta.getFecha() != null
				? venta.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
				: "");
		resp.put("empleado", venta.getEmpleado() != null
				? venta.getEmpleado().getNombre() + " " + venta.getEmpleado().getApellidoPaterno() + " " + venta.getEmpleado().getApellidoMaterno()
				: "");
		resp.put("cliente", venta.getCliente() != null
				? venta.getCliente().getNombre() + " " + venta.getCliente().getApellidoPaterno() + " " + venta.getCliente().getApellidoMaterno()
				: "");
		resp.put("direccion", venta.getCliente() != null ? venta.getCliente().getDireccion() : "");
		resp.put("telefono", venta.getCliente() != null ? venta.getCliente().getTelefono() : "");
		resp.put("detalles", detalles);
		resp.put("subtotal", subtotal);
		resp.put("igv", igv);
		resp.put("total", total);
		return resp;
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		ventaService.delete(id);
		return "redirect:/venta/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		ventaService.enable(id);
		return "redirect:/venta/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		ventaService.delete(id);
		return "redirect:/venta/habilitar";
	}
}