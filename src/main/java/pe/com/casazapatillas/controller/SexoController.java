package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.SexoDTO;
import pe.com.casazapatillas.service.SexoService;

@Controller
@RequestMapping("/sexo")
public class SexoController {

	@Autowired
	private SexoService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "sexo/listar_sexo";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "sexo/habilitar_sexo";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		SexoDTO dto = new SexoDTO();
		dto.setEstado(true);
		modelo.addAttribute("sexo", dto);
		return "sexo/registrar_sexo";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("sexo") SexoDTO dto) {
		servicio.add(dto);
		return "redirect:/sexo/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("sexo", servicio.findById(id));
		return "sexo/actualizar_sexo";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("sexo") SexoDTO dto) {
		servicio.update(dto, id);
		return "redirect:/sexo/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/sexo/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/sexo/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/sexo/habilitar";
	}
}