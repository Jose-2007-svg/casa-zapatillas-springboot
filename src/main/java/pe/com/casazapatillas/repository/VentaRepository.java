package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.VentaEntity;

public interface VentaRepository extends JpaRepository<VentaEntity, Long> {
	@Query("select v from VentaEntity v where v.estado=true")
	List<VentaEntity> findAllCustom();
}