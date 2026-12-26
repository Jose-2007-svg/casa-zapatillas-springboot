package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.TallaEntity;

public interface TallaRepository extends JpaRepository<TallaEntity, Long> {
	@Query("select t from TallaEntity t where t.estado=true")
	List<TallaEntity> findAllCustom();
}