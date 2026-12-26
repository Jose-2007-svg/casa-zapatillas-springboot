package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.DetalleVentaDTO;
import pe.com.casazapatillas.entity.DetalleVentaEntity;
import pe.com.casazapatillas.entity.ZapatillaEntity;
import pe.com.casazapatillas.repository.DetalleVentaRepository;
import pe.com.casazapatillas.repository.ZapatillaRepository;
import pe.com.casazapatillas.service.DetalleVentaService;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

	@Autowired
	private DetalleVentaRepository repositorio;

	@Autowired
	private ZapatillaRepository zapatillaRepository;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<DetalleVentaDTO> findAll() {
		return repositorio.findAll().stream()
				.map(dv -> mapper.map(dv, DetalleVentaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<DetalleVentaDTO> findByVentaNumero(Long numero) {
		return repositorio.findByVentaNumero(numero).stream()
				.map(dv -> mapper.map(dv, DetalleVentaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public DetalleVentaDTO add(DetalleVentaDTO t) {
		DetalleVentaEntity obj = mapper.map(t, DetalleVentaEntity.class);
		DetalleVentaEntity saved = repositorio.save(obj);
		if (obj.getZapatilla() != null) {
			ZapatillaEntity zap = zapatillaRepository.findById(obj.getZapatilla().getCodigo()).orElse(null);
			if (zap != null) {
				zap.setStock(Math.max(0, zap.getStock() - obj.getCantidad()));
				zapatillaRepository.save(zap);
			}
		}
		return mapper.map(saved, DetalleVentaDTO.class);
	}
}