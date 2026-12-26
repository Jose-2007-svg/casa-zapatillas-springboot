package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.RolDTO;
import pe.com.casazapatillas.entity.RolEntity;
import pe.com.casazapatillas.repository.RolRepository;
import pe.com.casazapatillas.service.RolService;

@Service
public class RolServiceImpl implements RolService {

	@Autowired
	private RolRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<RolDTO> findAll() {
		return repositorio.findAll().stream()
				.map(r -> mapper.map(r, RolDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<RolDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(r -> mapper.map(r, RolDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public RolDTO findById(Long id) {
		return repositorio.findById(id)
				.map(r -> mapper.map(r, RolDTO.class))
				.orElse(null);
	}

	@Override
	public RolDTO add(RolDTO t) {
		RolEntity obj = mapper.map(t, RolEntity.class);
		return mapper.map(repositorio.save(obj), RolDTO.class);
	}

	@Override
	public RolDTO update(RolDTO t, Long id) {
		RolEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), RolDTO.class);
	}

	@Override
	public RolDTO delete(Long id) {
		RolEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), RolDTO.class);
	}

	@Override
	public RolDTO enable(Long id) {
		RolEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), RolDTO.class);
	}
}