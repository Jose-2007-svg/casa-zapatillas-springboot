package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.ProveedorDTO;
import pe.com.casazapatillas.service.DistritoService;
import pe.com.casazapatillas.service.ProveedorService;

@Controller
@RequestMapping("/proveedor")
public class ProveedorController {

	@Autowired
	private ProveedorService servicio;

	@Autowired
	private DistritoService distritoService;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "proveedor/listar_proveedor";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "proveedor/habilitar_proveedor";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		ProveedorDTO dto = new ProveedorDTO();
		dto.setEstado(true);
		modelo.addAttribute("proveedor", dto);
		modelo.addAttribute("distritos", distritoService.findAllCustom());
		return "proveedor/registrar_proveedor";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("proveedor") ProveedorDTO dto) {
		servicio.add(dto);
		return "redirect:/proveedor/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("proveedor", servicio.findById(id));
		modelo.addAttribute("distritos", distritoService.findAllCustom());
		return "proveedor/actualizar_proveedor";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("proveedor") ProveedorDTO dto) {
		servicio.update(dto, id);
		return "redirect:/proveedor/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/proveedor/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/proveedor/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/proveedor/habilitar";
	}
}