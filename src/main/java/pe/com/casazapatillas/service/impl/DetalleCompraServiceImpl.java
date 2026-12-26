package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.DetalleCompraDTO;
import pe.com.casazapatillas.entity.DetalleCompraEntity;
import pe.com.casazapatillas.entity.ZapatillaEntity;
import pe.com.casazapatillas.repository.DetalleCompraRepository;
import pe.com.casazapatillas.repository.ZapatillaRepository;
import pe.com.casazapatillas.service.DetalleCompraService;

@Service
public class DetalleCompraServiceImpl implements DetalleCompraService {

	@Autowired
	private DetalleCompraRepository repositorio;

	@Autowired
	private ZapatillaRepository zapatillaRepository;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<DetalleCompraDTO> findAll() {
		return repositorio.findAll().stream()
				.map(dc -> mapper.map(dc, DetalleCompraDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<DetalleCompraDTO> findByCompraNumero(Long numero) {
		return repositorio.findByCompraNumero(numero).stream()
				.map(dc -> mapper.map(dc, DetalleCompraDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public DetalleCompraDTO add(DetalleCompraDTO t) {
		DetalleCompraEntity obj = mapper.map(t, DetalleCompraEntity.class);
		DetalleCompraEntity saved = repositorio.save(obj);
		if (obj.getZapatilla() != null) {
			ZapatillaEntity zap = zapatillaRepository.findById(obj.getZapatilla().getCodigo()).orElse(null);
			if (zap != null) {
				zap.setStock(zap.getStock() + obj.getCantidad());
				zapatillaRepository.save(zap);
			}
		}
		return mapper.map(saved, DetalleCompraDTO.class);
	}
}