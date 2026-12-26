package pe.com.casazapatillas.entity;

import java.io.Serializable;
import java.time.LocalDate;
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
@Entity(name = "ZapatillaEntity")
@Table(name = "zapatilla")
public class ZapatillaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "codzap")
	private long codigo;

	@Column(name = "nomzap", length = 80, nullable = false)
	private String nombre;

	@Column(name = "deszap", length = 300, nullable = false)
	private String descripcion;

	@Column(name = "fecing", nullable = false)
	private LocalDate fechaIngreso;

	@Column(name = "preven", nullable = false)
	private double precioVenta;

	@Column(name = "precom", nullable = false)
	private double precioCompra;

	@Column(name = "stock", nullable = false)
	private int stock;

	@Column(name = "estzap", nullable = false)
	private boolean estado;

	@ManyToOne
	@JoinColumn(name = "codcat", nullable = false)
	private CategoriaEntity categoria;

	@ManyToOne
	@JoinColumn(name = "codmar", nullable = false)
	private MarcaEntity marca;

	@ManyToOne
	@JoinColumn(name = "codtal", nullable = false)
	private TallaEntity talla;

	@ManyToOne
	@JoinColumn(name = "codcol", nullable = false)
	private ColorEntity color;
}