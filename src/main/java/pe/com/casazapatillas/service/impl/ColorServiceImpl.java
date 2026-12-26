package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.ColorDTO;
import pe.com.casazapatillas.entity.ColorEntity;
import pe.com.casazapatillas.repository.ColorRepository;
import pe.com.casazapatillas.service.ColorService;

@Service
public class ColorServiceImpl implements ColorService {

	@Autowired
	private ColorRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<ColorDTO> findAll() {
		return repositorio.findAll().stream()
				.map(c -> mapper.map(c, ColorDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<ColorDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(c -> mapper.map(c, ColorDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public ColorDTO findById(Long id) {
		return repositorio.findById(id)
				.map(c -> mapper.map(c, ColorDTO.class))
				.orElse(null);
	}

	@Override
	public ColorDTO add(ColorDTO t) {
		ColorEntity obj = mapper.map(t, ColorEntity.class);
		return mapper.map(repositorio.save(obj), ColorDTO.class);
	}

	@Override
	public ColorDTO update(ColorDTO t, Long id) {
		ColorEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), ColorDTO.class);
	}

	@Override
	public ColorDTO delete(Long id) {
		ColorEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), ColorDTO.class);
	}

	@Override
	public ColorDTO enable(Long id) {
		ColorEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), ColorDTO.class);
	}
}