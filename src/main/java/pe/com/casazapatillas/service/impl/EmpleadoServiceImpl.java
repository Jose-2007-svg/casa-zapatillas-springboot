package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.EmpleadoDTO;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.entity.EmpleadoEntity;
import pe.com.casazapatillas.entity.RolEntity;
import pe.com.casazapatillas.entity.SexoEntity;
import pe.com.casazapatillas.entity.TipoDocumentoEntity;
import pe.com.casazapatillas.repository.EmpleadoRepository;
import pe.com.casazapatillas.service.EmpleadoService;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

	@Autowired
	private EmpleadoRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public List<EmpleadoDTO> findAll() {
		return repositorio.findAll().stream()
				.map(e -> mapper.map(e, EmpleadoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<EmpleadoDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(e -> mapper.map(e, EmpleadoDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public EmpleadoDTO findById(Long id) {
		return repositorio.findById(id)
				.map(e -> mapper.map(e, EmpleadoDTO.class))
				.orElse(null);
	}

	@Override
	public EmpleadoDTO findByUsuario(String usuario) {
		return repositorio.findByUsuario(usuario)
				.map(e -> mapper.map(e, EmpleadoDTO.class))
				.orElse(null);
	}

	@Override
	public EmpleadoDTO add(EmpleadoDTO t) {
		EmpleadoEntity obj = mapper.map(t, EmpleadoEntity.class);
		if (obj.getClave() != null && !obj.getClave().startsWith("$2a$")) {
			obj.setClave(passwordEncoder.encode(obj.getClave()));
		}
		return mapper.map(repositorio.save(obj), EmpleadoDTO.class);
	}

	@Override
	public EmpleadoDTO update(EmpleadoDTO t, Long id) {
		EmpleadoEntity obj = repositorio.findById(id).orElse(null);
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
		obj.setUsuario(t.getUsuario());
		if (t.getClave() != null && !t.getClave().isEmpty() && !t.getClave().startsWith("$2a$")) {
			obj.setClave(passwordEncoder.encode(t.getClave()));
		}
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
		if (t.getRol() != null) {
			obj.setRol(mapper.map(t.getRol(), RolEntity.class));
		}
		return mapper.map(repositorio.save(obj), EmpleadoDTO.class);
	}

	@Override
	public EmpleadoDTO delete(Long id) {
		EmpleadoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), EmpleadoDTO.class);
	}

	@Override
	public EmpleadoDTO enable(Long id) {
		EmpleadoEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), EmpleadoDTO.class);
	}
}