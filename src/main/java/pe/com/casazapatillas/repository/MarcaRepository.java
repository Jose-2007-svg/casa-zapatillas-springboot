package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.MarcaEntity;

public interface MarcaRepository extends JpaRepository<MarcaEntity, Long> {
	@Query("select m from MarcaEntity m where m.estado=true")
	List<MarcaEntity> findAllCustom();
}