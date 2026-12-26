package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.ColorEntity;

public interface ColorRepository extends JpaRepository<ColorEntity, Long> {
	@Query("select c from ColorEntity c where c.estado=true")
	List<ColorEntity> findAllCustom();
}