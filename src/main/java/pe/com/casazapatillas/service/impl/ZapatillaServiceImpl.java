package pe.com.casazapatillas.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.com.casazapatillas.dto.ZapatillaDTO;
import pe.com.casazapatillas.entity.CategoriaEntity;
import pe.com.casazapatillas.entity.ColorEntity;
import pe.com.casazapatillas.entity.MarcaEntity;
import pe.com.casazapatillas.entity.TallaEntity;
import pe.com.casazapatillas.entity.ZapatillaEntity;
import pe.com.casazapatillas.repository.ZapatillaRepository;
import pe.com.casazapatillas.service.ZapatillaService;

@Service
public class ZapatillaServiceImpl implements ZapatillaService {

	@Autowired
	private ZapatillaRepository repositorio;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<ZapatillaDTO> findAll() {
		return repositorio.findAll().stream()
				.map(z -> mapper.map(z, ZapatillaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public List<ZapatillaDTO> findAllCustom() {
		return repositorio.findAllCustom().stream()
				.map(z -> mapper.map(z, ZapatillaDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public ZapatillaDTO findById(Long id) {
		return repositorio.findById(id)
				.map(z -> mapper.map(z, ZapatillaDTO.class))
				.orElse(null);
	}

	@Override
	public ZapatillaDTO add(ZapatillaDTO t) {
		ZapatillaEntity obj = mapper.map(t, ZapatillaEntity.class);
		return mapper.map(repositorio.save(obj), ZapatillaDTO.class);
	}

	@Override
	public ZapatillaDTO update(ZapatillaDTO t, Long id) {
		ZapatillaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setNombre(t.getNombre());
		obj.setDescripcion(t.getDescripcion());
		obj.setFechaIngreso(t.getFechaIngreso());
		obj.setPrecioVenta(t.getPrecioVenta());
		obj.setPrecioCompra(t.getPrecioCompra());
		obj.setStock(t.getStock());
		obj.setEstado(t.isEstado());
		if (t.getCategoria() != null) {
			obj.setCategoria(mapper.map(t.getCategoria(), CategoriaEntity.class));
		}
		if (t.getMarca() != null) {
			obj.setMarca(mapper.map(t.getMarca(), MarcaEntity.class));
		}
		if (t.getTalla() != null) {
			obj.setTalla(mapper.map(t.getTalla(), TallaEntity.class));
		}
		if (t.getColor() != null) {
			obj.setColor(mapper.map(t.getColor(), ColorEntity.class));
		}
		return mapper.map(repositorio.save(obj), ZapatillaDTO.class);
	}

	@Override
	public ZapatillaDTO delete(Long id) {
		ZapatillaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(false);
		return mapper.map(repositorio.save(obj), ZapatillaDTO.class);
	}

	@Override
	public ZapatillaDTO enable(Long id) {
		ZapatillaEntity obj = repositorio.findById(id).orElse(null);
		if (obj == null) {
			return null;
		}
		obj.setEstado(true);
		return mapper.map(repositorio.save(obj), ZapatillaDTO.class);
	}
}