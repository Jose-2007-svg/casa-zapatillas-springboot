package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.RolDTO;
import pe.com.casazapatillas.service.RolService;

@Controller
@RequestMapping("/rol")
public class RolController {

	@Autowired
	private RolService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "rol/listar_rol";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "rol/habilitar_rol";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		RolDTO dto = new RolDTO();
		dto.setEstado(true);
		modelo.addAttribute("rol", dto);
		return "rol/registrar_rol";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("rol") RolDTO dto) {
		servicio.add(dto);
		return "redirect:/rol/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("rol", servicio.findById(id));
		return "rol/actualizar_rol";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("rol") RolDTO dto) {
		servicio.update(dto, id);
		return "redirect:/rol/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/rol/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/rol/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/rol/habilitar";
	}
}