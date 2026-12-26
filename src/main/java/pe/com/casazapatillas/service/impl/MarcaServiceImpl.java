package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.MarcaDTO;
import pe.com.casazapatillas.entity.MarcaEntity;
import pe.com.casazapatillas.repository.MarcaRepository;
import pe.com.casazapatillas.service.MarcaService;

@Service
public class MarcaServiceImpl implements MarcaService {

	@Autowired
	private MarcaRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<MarcaDTO> findAll() {
		return repositorio.findAll().stream()
				.map(m -> mapper.map(m, MarcaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<MarcaDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(m -> mapper.map(m, MarcaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public MarcaDTO findById(Long id) {
		return repositorio.findById(id)
				.map(m -> mapper.map(m, MarcaDTO.class))
				.orElse(null);
	}

	@Override
	public MarcaDTO add(MarcaDTO t) {
		MarcaEntity obj = mapper.map(t, MarcaEntity.class);
		return mapper.map(repositorio.save(obj), MarcaDTO.class);
	}

	@Override
	public MarcaDTO update(MarcaDTO t, Long id) {
		MarcaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), MarcaDTO.class);
	}

	@Override
	public MarcaDTO delete(Long id) {
		MarcaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), MarcaDTO.class);
	}

	@Override
	public MarcaDTO enable(Long id) {
		MarcaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), MarcaDTO.class);
	}
}