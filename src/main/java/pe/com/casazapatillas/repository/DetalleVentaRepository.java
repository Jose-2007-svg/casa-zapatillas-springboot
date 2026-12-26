package pe.com.casazapatillas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.com.casazapatillas.entity.DetalleVentaEntity;

public interface DetalleVentaRepository extends JpaRepository<DetalleVentaEntity, Long> {
	@Query("select dv from DetalleVentaEntity dv where dv.venta.numero=:numero")
	List<DetalleVentaEntity> findByVentaNumero(@Param("numero") long numero);
}