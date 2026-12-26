package pe.com.casazapatillas.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "DetalleVentaEntity")
@Table(name = "detalleventa")
public class DetalleVentaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "nrodetven")
	private long numero;

	@Column(name = "preven", nullable = false)
	private double precio;

	@Column(name = "canven", nullable = false)
	private int cantidad;

	@ManyToOne
	@JoinColumn(name = "nroven", nullable = false)
	private VentaEntity venta;

	@ManyToOne
	@JoinColumn(name = "codzap", nullable = false)
	private ZapatillaEntity zapatilla;
}