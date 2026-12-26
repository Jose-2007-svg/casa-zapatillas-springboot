package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.TallaDTO;
import pe.com.casazapatillas.service.TallaService;

@Controller
@RequestMapping("/talla")
public class TallaController {

	@Autowired
	private TallaService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "talla/listar_talla";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "talla/habilitar_talla";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		TallaDTO dto = new TallaDTO();
		dto.setEstado(true);
		modelo.addAttribute("talla", dto);
		return "talla/registrar_talla";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("talla") TallaDTO dto) {
		servicio.add(dto);
		return "redirect:/talla/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("talla", servicio.findById(id));
		return "talla/actualizar_talla";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("talla") TallaDTO dto) {
		servicio.update(dto, id);
		return "redirect:/talla/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/talla/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/talla/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/talla/habilitar";
	}
}