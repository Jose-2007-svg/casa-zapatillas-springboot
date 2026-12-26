package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.CategoriaDTO;
import pe.com.casazapatillas.entity.CategoriaEntity;
import pe.com.casazapatillas.repository.CategoriaRepository;
import pe.com.casazapatillas.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

	@Autowired
	private CategoriaRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<CategoriaDTO> findAll() {
		return repositorio.findAll().stream()
				.map(c -> mapper.map(c, CategoriaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<CategoriaDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(c -> mapper.map(c, CategoriaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public CategoriaDTO findById(Long id) {
		return repositorio.findById(id)
				.map(c -> mapper.map(c, CategoriaDTO.class))
				.orElse(null);
	}

	@Override
	public CategoriaDTO add(CategoriaDTO t) {
		CategoriaEntity obj = mapper.map(t, CategoriaEntity.class);
		return mapper.map(repositorio.save(obj), CategoriaDTO.class);
	}

	@Override
	public CategoriaDTO update(CategoriaDTO t, Long id) {
		CategoriaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), CategoriaDTO.class);
	}

	@Override
	public CategoriaDTO delete(Long id) {
		CategoriaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), CategoriaDTO.class);
	}

	@Override
	public CategoriaDTO enable(Long id) {
		CategoriaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), CategoriaDTO.class);
	}
}