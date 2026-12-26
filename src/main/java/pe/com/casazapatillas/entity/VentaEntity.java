package pe.com.casazapatillas.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Entity(name = "VentaEntity")
@Table(name = "venta")
public class VentaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "nroven")
	private long numero;

	@Column(name = "fecven", nullable = false)
	private LocalDateTime fecha;

	@Column(name = "estven", nullable = false)
	private boolean estado;

	@ManyToOne
	@JoinColumn(name = "codcli", nullable = false)
	private ClienteEntity cliente;

	@ManyToOne
	@JoinColumn(name = "codemp", nullable = false)
	private EmpleadoEntity empleado;
}