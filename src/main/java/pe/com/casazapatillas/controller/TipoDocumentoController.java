package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.TipoDocumentoDTO;
import pe.com.casazapatillas.service.TipoDocumentoService;

@Controller
@RequestMapping("/tipodocumento")
public class TipoDocumentoController {

	@Autowired
	private TipoDocumentoService servicio;

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "tipodocumento/listar_tipodocumento";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "tipodocumento/habilitar_tipodocumento";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		TipoDocumentoDTO dto = new TipoDocumentoDTO();
		dto.setEstado(true);
		modelo.addAttribute("tipodocumento", dto);
		return "tipodocumento/registrar_tipodocumento";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("tipodocumento") TipoDocumentoDTO dto) {
		servicio.add(dto);
		return "redirect:/tipodocumento/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("tipodocumento", servicio.findById(id));
		return "tipodocumento/actualizar_tipodocumento";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("tipodocumento") TipoDocumentoDTO dto) {
		servicio.update(dto, id);
		return "redirect:/tipodocumento/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/tipodocumento/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/tipodocumento/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/tipodocumento/habilitar";
	}
}