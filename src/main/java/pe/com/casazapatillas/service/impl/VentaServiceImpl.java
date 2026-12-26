package pe.com.casazapatillas.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.VentaDTO;
import pe.com.casazapatillas.entity.ClienteEntity;
import pe.com.casazapatillas.entity.EmpleadoEntity;
import pe.com.casazapatillas.entity.VentaEntity;
import pe.com.casazapatillas.repository.VentaRepository;
import pe.com.casazapatillas.service.VentaService;

@Service
public class VentaServiceImpl implements VentaService {

	@Autowired
	private VentaRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<VentaDTO> findAll() {
		return repositorio.findAll().stream()
				.map(v -> mapper.map(v, VentaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<VentaDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(v -> mapper.map(v, VentaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public VentaDTO findById(Long id) {
		return repositorio.findById(id)
				.map(v -> mapper.map(v, VentaDTO.class))
				.orElse(null);
	}

	@Override
	public VentaDTO add(VentaDTO t) {
		VentaEntity obj = mapper.map(t, VentaEntity.class);
		if (obj.getFecha() == null) {
			obj.setFecha(LocalDateTime.now());
		}
		return mapper.map(repositorio.save(obj), VentaDTO.class);
	}

	@Override
	public VentaDTO update(VentaDTO t, Long id) {
		VentaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setFecha(t.getFecha());
		obj.setEstado(t.isEstado());
		if (t.getCliente() != null) {
			obj.setCliente(mapper.map(t.getCliente(), ClienteEntity.class));
		}
		if (t.getEmpleado() != null) {
			obj.setEmpleado(mapper.map(t.getEmpleado(), EmpleadoEntity.class));
		}
		return mapper.map(repositorio.save(obj), VentaDTO.class);
	}

	@Override
	public VentaDTO delete(Long id) {
		VentaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), VentaDTO.class);
	}

	@Override
	public VentaDTO enable(Long id) {
		VentaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), VentaDTO.class);
	}
}