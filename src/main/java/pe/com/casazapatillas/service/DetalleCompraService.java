package pe.com.casazapatillas.service;

import java.util.List;
import pe.com.casazapatillas.dto.DetalleCompraDTO;

public interface DetalleCompraService {
	List<DetalleCompraDTO> findAll();
	List<DetalleCompraDTO> findByCompraNumero(Long numero);
	DetalleCompraDTO add(DetalleCompraDTO t);
}