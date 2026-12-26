package pe.com.casazapatillas.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.CompraDTO;
import pe.com.casazapatillas.entity.CompraEntity;
import pe.com.casazapatillas.entity.EmpleadoEntity;
import pe.com.casazapatillas.entity.ProveedorEntity;
import pe.com.casazapatillas.repository.CompraRepository;
import pe.com.casazapatillas.service.CompraService;

@Service
public class CompraServiceImpl implements CompraService {

	@Autowired
	private CompraRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<CompraDTO> findAll() {
		return repositorio.findAll().stream()
				.map(c -> mapper.map(c, CompraDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<CompraDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(c -> mapper.map(c, CompraDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public CompraDTO findById(Long id) {
		return repositorio.findById(id)
				.map(c -> mapper.map(c, CompraDTO.class))
				.orElse(null);
	}

	@Override
	public CompraDTO add(CompraDTO t) {
		CompraEntity obj = mapper.map(t, CompraEntity.class);
		if (obj.getFecha() == null) {
			obj.setFecha(LocalDateTime.now());
		}
		return mapper.map(repositorio.save(obj), CompraDTO.class);
	}

	@Override
	public CompraDTO update(CompraDTO t, Long id) {
		CompraEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setFecha(t.getFecha());
		obj.setEstado(t.isEstado());
		if (t.getProveedor() != null) {
			obj.setProveedor(mapper.map(t.getProveedor(), ProveedorEntity.class));
		}
		if (t.getEmpleado() != null) {
			obj.setEmpleado(mapper.map(t.getEmpleado(), EmpleadoEntity.class));
		}
		return mapper.map(repositorio.save(obj), CompraDTO.class);
	}

	@Override
	public CompraDTO delete(Long id) {
		CompraEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), CompraDTO.class);
	}

	@Override
	public CompraDTO enable(Long id) {
		CompraEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), CompraDTO.class);
	}
}