package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.TipoDocumentoDTO;
import pe.com.casazapatillas.entity.TipoDocumentoEntity;
import pe.com.casazapatillas.repository.TipoDocumentoRepository;
import pe.com.casazapatillas.service.TipoDocumentoService;

@Service
public class TipoDocumentoServiceImpl implements TipoDocumentoService {

	@Autowired
	private TipoDocumentoRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<TipoDocumentoDTO> findAll() {
		return repositorio.findAll().stream()
				.map(td -> mapper.map(td, TipoDocumentoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<TipoDocumentoDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(td -> mapper.map(td, TipoDocumentoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public TipoDocumentoDTO findById(Long id) {
		return repositorio.findById(id)
				.map(td -> mapper.map(td, TipoDocumentoDTO.class))
				.orElse(null);
	}

	@Override
	public TipoDocumentoDTO add(TipoDocumentoDTO t) {
		TipoDocumentoEntity obj = mapper.map(t, TipoDocumentoEntity.class);
		return mapper.map(repositorio.save(obj), TipoDocumentoDTO.class);
	}

	@Override
	public TipoDocumentoDTO update(TipoDocumentoDTO t, Long id) {
		TipoDocumentoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setEstado(t.isEstado());
		return mapper.map(repositorio.save(obj), TipoDocumentoDTO.class);
	}

	@Override
	public TipoDocumentoDTO delete(Long id) {
		TipoDocumentoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), TipoDocumentoDTO.class);
	}

	@Override
	public TipoDocumentoDTO enable(Long id) {
		TipoDocumentoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), TipoDocumentoDTO.class);
	}
}