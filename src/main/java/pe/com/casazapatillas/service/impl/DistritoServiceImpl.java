package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.DistritoDTO;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.repository.DistritoRepository;
import pe.com.casazapatillas.service.DistritoService;

@Service
public class DistritoServiceImpl implements DistritoService {

	@Autowired
	private DistritoRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<DistritoDTO> findAll() {
		return repositorio.findAll().stream()
				.map(d -> mapper.map(d, DistritoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<DistritoDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(d -> mapper.map(d, DistritoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public DistritoDTO findById(Long id) {
		return repositorio.findById(id)
				.map(d -> mapper.map(d, DistritoDTO.class))
				.orElse(null);
	}

	@Override
	public DistritoDTO add(DistritoDTO t) {
		DistritoEntity obj = mapper.map(t, DistritoEntity.class);
		return mapper.map(repositorio.save(obj), DistritoDTO.class);
	}

	@Override
	public DistritoDTO update(DistritoDTO t, Long id) {
		DistritoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), DistritoDTO.class);
	}

	@Override
	public DistritoDTO delete(Long id) {
		DistritoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), DistritoDTO.class);
	}

	@Override
	public DistritoDTO enable(Long id) {
		DistritoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), DistritoDTO.class);
	}
}