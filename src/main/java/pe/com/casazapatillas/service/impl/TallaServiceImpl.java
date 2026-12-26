package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.TallaDTO;
import pe.com.casazapatillas.entity.TallaEntity;
import pe.com.casazapatillas.repository.TallaRepository;
import pe.com.casazapatillas.service.TallaService;

@Service
public class TallaServiceImpl implements TallaService {

	@Autowired
	private TallaRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<TallaDTO> findAll() {
		return repositorio.findAll().stream()
				.map(t -> mapper.map(t, TallaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<TallaDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(t -> mapper.map(t, TallaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public TallaDTO findById(Long id) {
		return repositorio.findById(id)
				.map(t -> mapper.map(t, TallaDTO.class))
				.orElse(null);
	}

	@Override
	public TallaDTO add(TallaDTO t) {
		TallaEntity obj = mapper.map(t, TallaEntity.class);
		return mapper.map(repositorio.save(obj), TallaDTO.class);
	}

	@Override
	public TallaDTO update(TallaDTO t, Long id) {
		TallaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), TallaDTO.class);
	}

	@Override
	public TallaDTO delete(Long id) {
		TallaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), TallaDTO.class);
	}

	@Override
	public TallaDTO enable(Long id) {
		TallaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), TallaDTO.class);
	}
}