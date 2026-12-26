package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.EmpleadoDTO;
import pe.com.casazapatillas.service.DistritoService;
import pe.com.casazapatillas.service.EmpleadoService;
import pe.com.casazapatillas.service.RolService;
import pe.com.casazapatillas.service.SexoService;
import pe.com.casazapatillas.service.TipoDocumentoService;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController {

	@Autowired
	private EmpleadoService servicio;

	@Autowired
	private DistritoService distritoService;

	@Autowired
	private SexoService sexoService;

	@Autowired
	private TipoDocumentoService tipoDocumentoService;

	@Autowired
	private RolService rolService;

	private void cargarCombos(Model modelo) {
		modelo.addAttribute("distritos", distritoService.findAllCustom());
		modelo.addAttribute("sexos", sexoService.findAllCustom());
		modelo.addAttribute("tiposDocumento", tipoDocumentoService.findAllCustom());
		modelo.addAttribute("roles", rolService.findAllCustom());
	}

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "empleado/listar_empleado";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "empleado/habilitar_empleado";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		EmpleadoDTO dto = new EmpleadoDTO();
		dto.setEstado(true);
		modelo.addAttribute("empleado", dto);
		cargarCombos(modelo);
		return "empleado/registrar_empleado";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("empleado") EmpleadoDTO dto) {
		servicio.add(dto);
		return "redirect:/empleado/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("empleado", servicio.findById(id));
		cargarCombos(modelo);
		return "empleado/actualizar_empleado";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("empleado") EmpleadoDTO dto) {
		servicio.update(dto, id);
		return "redirect:/empleado/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/empleado/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/empleado/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/empleado/habilitar";
	}
}