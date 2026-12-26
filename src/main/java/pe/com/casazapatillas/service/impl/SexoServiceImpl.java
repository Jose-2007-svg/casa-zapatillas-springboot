package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.SexoDTO;
import pe.com.casazapatillas.entity.SexoEntity;
import pe.com.casazapatillas.repository.SexoRepository;
import pe.com.casazapatillas.service.SexoService;

@Service
public class SexoServiceImpl implements SexoService {

	@Autowired
	private SexoRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<SexoDTO> findAll() {
		return repositorio.findAll().stream()
				.map(s -> mapper.map(s, SexoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<SexoDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(s -> mapper.map(s, SexoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public SexoDTO findById(Long id) {
		return repositorio.findById(id)
				.map(s -> mapper.map(s, SexoDTO.class))
				.orElse(null);
	}

	@Override
	public SexoDTO add(SexoDTO t) {
		SexoEntity obj = mapper.map(t, SexoEntity.class);
		return mapper.map(repositorio.save(obj), SexoDTO.class);
	}

	@Override
	public SexoDTO update(SexoDTO t, Long id) {
		SexoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), SexoDTO.class);
	}

	@Override
	public SexoDTO delete(Long id) {
		SexoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), SexoDTO.class);
	}

	@Override
	public SexoDTO enable(Long id) {
		SexoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), SexoDTO.class);
	}
}