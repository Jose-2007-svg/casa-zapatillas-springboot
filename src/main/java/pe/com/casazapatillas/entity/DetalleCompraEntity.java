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
@Entity(name = "DetalleCompraEntity")
@Table(name = "detallecompra")
public class DetalleCompraEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "nrodetcom")
	private long numero;

	@Column(name = "precom", nullable = false)
	private double precio;

	@Column(name = "cancom", nullable = false)
	private int cantidad;

	@ManyToOne
	@JoinColumn(name = "nrocom", nullable = false)
	private CompraEntity compra;

	@ManyToOne
	@JoinColumn(name = "codzap", nullable = false)
	private ZapatillaEntity zapatilla;
}