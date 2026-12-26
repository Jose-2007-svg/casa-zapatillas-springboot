package pe.com.casazapatillas.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.EmpleadoEntity;

public interface EmpleadoRepository extends JpaRepository<EmpleadoEntity, Long> {
	@Query("select e from EmpleadoEntity e where e.estado=true")
	List<EmpleadoEntity> findAllCustom();

	Optional<EmpleadoEntity> findByUsuario(String usuario);
}