package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.ClienteDTO;
import pe.com.casazapatillas.service.ClienteService;
import pe.com.casazapatillas.service.DistritoService;
import pe.com.casazapatillas.service.SexoService;
import pe.com.casazapatillas.service.TipoDocumentoService;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

	@Autowired
	private ClienteService servicio;

	@Autowired
	private DistritoService distritoService;

	@Autowired
	private SexoService sexoService;

	@Autowired
	private TipoDocumentoService tipoDocumentoService;

	private void cargarCombos(Model modelo) {
		modelo.addAttribute("distritos", distritoService.findAllCustom());
		modelo.addAttribute("sexos", sexoService.findAllCustom());
		modelo.addAttribute("tiposDocumento", tipoDocumentoService.findAllCustom());
	}

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "cliente/listar_cliente";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "cliente/habilitar_cliente";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		ClienteDTO dto = new ClienteDTO();
		dto.setEstado(true);
		modelo.addAttribute("cliente", dto);
		cargarCombos(modelo);
		return "cliente/registrar_cliente";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("cliente") ClienteDTO dto) {
		servicio.add(dto);
		return "redirect:/cliente/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("cliente", servicio.findById(id));
		cargarCombos(modelo);
		return "cliente/actualizar_cliente";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("cliente") ClienteDTO dto) {
		servicio.update(dto, id);
		return "redirect:/cliente/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/cliente/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/cliente/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/cliente/habilitar";
	}
}