package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.ProveedorDTO;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.entity.ProveedorEntity;
import pe.com.casazapatillas.repository.ProveedorRepository;
import pe.com.casazapatillas.service.ProveedorService;

@Service
public class ProveedorServiceImpl implements ProveedorService {

	@Autowired
	private ProveedorRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<ProveedorDTO> findAll() {
		return repositorio.findAll().stream()
				.map(p -> mapper.map(p, ProveedorDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<ProveedorDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(p -> mapper.map(p, ProveedorDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public ProveedorDTO findById(Long id) {
		return repositorio.findById(id)
				.map(p -> mapper.map(p, ProveedorDTO.class))
				.orElse(null);
	}

	@Override
	public ProveedorDTO add(ProveedorDTO t) {
		ProveedorEntity obj = mapper.map(t, ProveedorEntity.class);
		return mapper.map(repositorio.save(obj), ProveedorDTO.class);
	}

	@Override
	public ProveedorDTO update(ProveedorDTO t, Long id) {
		ProveedorEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setRazonSocial(t.getRazonSocial());
		obj.setRuc(t.getRuc());
		obj.setDireccion(t.getDireccion());
		obj.setTelefono(t.getTelefono());
		obj.setCorreo(t.getCorreo());
		obj.setContacto(t.getContacto());
		obj.setEstado(t.isEstado());
		if (t.getDistrito() != null) {
			obj.setDistrito(mapper.map(t.getDistrito(), DistritoEntity.class));
		}
		return mapper.map(repositorio.save(obj), ProveedorDTO.class);
	}

	@Override
	public ProveedorDTO delete(Long id) {
		ProveedorEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), ProveedorDTO.class);
	}

	@Override
	public ProveedorDTO enable(Long id) {
		ProveedorEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), ProveedorDTO.class);
	}
}