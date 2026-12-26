package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.MarcaDTO;
import pe.com.casazapatillas.service.MarcaService;

@Controller
@RequestMapping("/marca")
public class MarcaController {

	@Autowired
	private MarcaService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "marca/listar_marca";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "marca/habilitar_marca";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		MarcaDTO dto = new MarcaDTO();
		dto.setEstado(true);
		modelo.addAttribute("marca", dto);
		return "marca/registrar_marca";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("marca") MarcaDTO dto) {
		servicio.add(dto);
		return "redirect:/marca/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("marca", servicio.findById(id));
		return "marca/actualizar_marca";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("marca") MarcaDTO dto) {
		servicio.update(dto, id);
		return "redirect:/marca/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/marca/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/marca/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/marca/habilitar";
	}
}