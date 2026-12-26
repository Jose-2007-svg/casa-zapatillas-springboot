package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.DistritoEntity;

public interface DistritoRepository extends JpaRepository<DistritoEntity, Long> {
	@Query("select d from DistritoEntity d where d.estado=true")
	List<DistritoEntity> findAllCustom();
}