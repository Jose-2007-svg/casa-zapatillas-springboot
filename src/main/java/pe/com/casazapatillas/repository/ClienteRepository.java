package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.com.casazapatillas.entity.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
	@Query("select c from ClienteEntity c where c.estado=true")
	List<ClienteEntity> findAllCustom();
}