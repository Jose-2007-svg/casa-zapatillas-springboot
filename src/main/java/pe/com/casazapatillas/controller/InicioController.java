package pe.com.casazapatillas.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pe.com.casazapatillas.security.EmpleadoUserDetails;
import pe.com.casazapatillas.service.ClienteService;
import pe.com.casazapatillas.service.CompraService;
import pe.com.casazapatillas.service.VentaService;
import pe.com.casazapatillas.service.ZapatillaService;

@Controller
public class InicioController {

	private final ZapatillaService zapatillaService;
	private final ClienteService clienteService;
	private final VentaService ventaService;
	private final CompraService compraService;

	public InicioController(ZapatillaService zapatillaService, ClienteService clienteService,
			VentaService ventaService, CompraService compraService) {
		this.zapatillaService = zapatillaService;
		this.clienteService = clienteService;
		this.ventaService = ventaService;
		this.compraService = compraService;
	}

	@GetMapping({ "/", "/login" })
	public String mostrarLogin() {
		return "login";
	}

	@GetMapping("/menuprincipal")
	public String mostrarMenuPrincipal(Model modelo,
			@AuthenticationPrincipal EmpleadoUserDetails empleado) {
		modelo.addAttribute("nombrecompleto", empleado.getNombrecompleto());
		modelo.addAttribute("codigo", empleado.getCodigo());
		modelo.addAttribute("usuario", empleado.getUsuario());
		modelo.addAttribute("rol", empleado.getRol());
		modelo.addAttribute("totalZapatillas", zapatillaService.findAllCustom().size());
		modelo.addAttribute("totalClientes", clienteService.findAllCustom().size());
		modelo.addAttribute("totalVentas", ventaService.findAllCustom().size());
		modelo.addAttribute("totalCompras", compraService.findAllCustom().size());
		return "menuprincipal";
	}
}