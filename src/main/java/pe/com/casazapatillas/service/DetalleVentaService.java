package pe.com.casazapatillas.service;

import java.util.List;
import pe.com.casazapatillas.dto.DetalleVentaDTO;

public interface DetalleVentaService {
	List<DetalleVentaDTO> findAll();
	List<DetalleVentaDTO> findByVentaNumero(Long numero);
	DetalleVentaDTO add(DetalleVentaDTO t);
}