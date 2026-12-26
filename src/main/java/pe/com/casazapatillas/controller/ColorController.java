package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.ColorDTO;
import pe.com.casazapatillas.service.ColorService;

@Controller
@RequestMapping("/color")
public class ColorController {

	@Autowired
	private ColorService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "color/listar_color";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "color/habilitar_color";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		ColorDTO dto = new ColorDTO();
		dto.setEstado(true);
		modelo.addAttribute("color", dto);
		return "color/registrar_color";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("color") ColorDTO dto) {
		servicio.add(dto);
		return "redirect:/color/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("color", servicio.findById(id));
		return "color/actualizar_color";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("color") ColorDTO dto) {
		servicio.update(dto, id);
		return "redirect:/color/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/color/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/color/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/color/habilitar";
	}
}