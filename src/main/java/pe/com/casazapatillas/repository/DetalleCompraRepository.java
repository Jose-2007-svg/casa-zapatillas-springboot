package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.com.casazapatillas.entity.DetalleCompraEntity;

public interface DetalleCompraRepository extends JpaRepository<DetalleCompraEntity, Long> {
	@Query("select dc from DetalleCompraEntity dc where dc.compra.numero=:numero")
	List<DetalleCompraEntity> findByCompraNumero(@Param("numero") long numero);
}