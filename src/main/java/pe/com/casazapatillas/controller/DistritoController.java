package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.DistritoDTO;
import pe.com.casazapatillas.service.DistritoService;

@Controller
@RequestMapping("/distrito")
public class DistritoController {

	@Autowired
	private DistritoService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "distrito/listar_distrito";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "distrito/habilitar_distrito";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		DistritoDTO dto = new DistritoDTO();
		dto.setEstado(true);
		modelo.addAttribute("distrito", dto);
		return "distrito/registrar_distrito";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("distrito") DistritoDTO dto) {
		servicio.add(dto);
		return "redirect:/distrito/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("distrito", servicio.findById(id));
		return "distrito/actualizar_distrito";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("distrito") DistritoDTO dto) {
		servicio.update(dto, id);
		return "redirect:/distrito/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/distrito/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/distrito/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/distrito/habilitar";
	}
}