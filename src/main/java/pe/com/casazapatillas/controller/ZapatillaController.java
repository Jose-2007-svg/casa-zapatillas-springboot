package pe.com.casazapatillas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.casazapatillas.dto.ZapatillaDTO;
import pe.com.casazapatillas.service.CategoriaService;
import pe.com.casazapatillas.service.ColorService;
import pe.com.casazapatillas.service.MarcaService;
import pe.com.casazapatillas.service.TallaService;
import pe.com.casazapatillas.service.ZapatillaService;

@Controller
@RequestMapping("/zapatilla")
public class ZapatillaController {

	@Autowired
	private ZapatillaService servicio;

	@Autowired
	private CategoriaService categoriaService;

	@Autowired
	private MarcaService marcaService;

	@Autowired
	private TallaService tallaService;

	@Autowired
	private ColorService colorService;

	private void cargarCombos(Model modelo) {
		modelo.addAttribute("categorias", categoriaService.findAllCustom());
		modelo.addAttribute("marcas", marcaService.findAllCustom());
		modelo.addAttribute("tallas", tallaService.findAllCustom());
		modelo.addAttribute("colores", colorService.findAllCustom());
	}

	@GetMapping("/mostrar")
	public String mostrar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAllCustom());
		return "zapatilla/listar_zapatilla";
	}

	@GetMapping("/habilitar")
	public String mostrarHabilitar(Model modelo) {
		modelo.addAttribute("lista", servicio.findAll());
		return "zapatilla/habilitar_zapatilla";
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model modelo) {
		ZapatillaDTO dto = new ZapatillaDTO();
		dto.setEstado(true);
		modelo.addAttribute("zapatilla", dto);
		cargarCombos(modelo);
		return "zapatilla/registrar_zapatilla";
	}

	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("zapatilla") ZapatillaDTO dto) {
		servicio.add(dto);
		return "redirect:/zapatilla/mostrar";
	}

	@GetMapping("/actualiza/{id}")
	public String mostrarActualizar(@PathVariable("id") Long id, Model modelo) {
		modelo.addAttribute("zapatilla", servicio.findById(id));
		cargarCombos(modelo);
		return "zapatilla/actualizar_zapatilla";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable("id") Long id, @ModelAttribute("zapatilla") ZapatillaDTO dto) {
		servicio.update(dto, id);
		return "redirect:/zapatilla/mostrar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/zapatilla/mostrar";
	}

	@GetMapping("/habilitar/{id}")
	public String habilitar(@PathVariable("id") Long id) {
		servicio.enable(id);
		return "redirect:/zapatilla/habilitar";
	}

	@GetMapping("/deshabilitar/{id}")
	public String deshabilitar(@PathVariable("id") Long id) {
		servicio.delete(id);
		return "redirect:/zapatilla/habilitar";
	}
}