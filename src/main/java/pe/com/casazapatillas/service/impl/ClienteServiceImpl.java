package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.ClienteDTO;
import pe.com.casazapatillas.entity.ClienteEntity;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.entity.SexoEntity;
import pe.com.casazapatillas.entity.TipoDocumentoEntity;
import pe.com.casazapatillas.repository.ClienteRepository;
import pe.com.casazapatillas.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<ClienteDTO> findAll() {
		return repositorio.findAll().stream()
				.map(c -> mapper.map(c, ClienteDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<ClienteDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(c -> mapper.map(c, ClienteDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public ClienteDTO findById(Long id) {
		return repositorio.findById(id)
				.map(c -> mapper.map(c, ClienteDTO.class))
				.orElse(null);
	}

	@Override
	public ClienteDTO add(ClienteDTO t) {
		ClienteEntity obj = mapper.map(t, ClienteEntity.class);
		return mapper.map(repositorio.save(obj), ClienteDTO.class);
	}

	@Override
	public ClienteDTO update(ClienteDTO t, Long id) {
		ClienteEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setApellidoPaterno(t.getApellidoPaterno());
		obj.setApellidoMaterno(t.getApellidoMaterno());
		obj.setNumeroDocumento(t.getNumeroDocumento());
		obj.setFechaNacimiento(t.getFechaNacimiento());
		obj.setNacionalidad(t.getNacionalidad());
		obj.setDireccion(t.getDireccion());
		obj.setTelefono(t.getTelefono());
		obj.setCelular(t.getCelular());
		obj.setCorreo(t.getCorreo());
		obj.setEstado(t.isEstado());
		if (t.getDistrito() != null) {
			obj.setDistrito(mapper.map(t.getDistrito(), DistritoEntity.class));
		}
		if (t.getSexo() != null) {
			obj.setSexo(mapper.map(t.getSexo(), SexoEntity.class));
		}
		if (t.getTipoDocumento() != null) {
			obj.setTipoDocumento(mapper.map(t.getTipoDocumento(), TipoDocumentoEntity.class));
		}
		return mapper.map(repositorio.save(obj), ClienteDTO.class);
	}

	@Override
	public ClienteDTO delete(Long id) {
		ClienteEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), ClienteDTO.class);
	}

	@Override
	public ClienteDTO enable(Long id) {
		ClienteEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), ClienteDTO.class);
	}
}