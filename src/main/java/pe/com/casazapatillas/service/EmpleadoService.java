package pe.com.casazapatillas.service;

import pe.com.casazapatillas.dto.EmpleadoDTO;
import pe.com.casazapatillas.service.generic.GenericoService;

public interface EmpleadoService extends GenericoService<EmpleadoDTO> {
	EmpleadoDTO findByUsuario(String usuario);
}