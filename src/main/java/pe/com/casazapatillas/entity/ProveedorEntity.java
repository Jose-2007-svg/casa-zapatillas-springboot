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
@Entity(name = "ProveedorEntity")
@Table(name = "proveedor")
public class ProveedorEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "codprov")
	private long codigo;

	@Column(name = "razonsocial", length = 100, nullable = false)
	private String razonSocial;

	@Column(name = "ruc", length = 11, nullable = false, unique = true)
	private String ruc;

	@Column(name = "direccion", length = 200, nullable = false)
	private String direccion;

	@Column(name = "telefono", length = 15, nullable = false)
	private String telefono;

	@Column(name = "correo", length = 100, nullable = false)
	private String correo;

	@Column(name = "contacto", length = 80, nullable = false)
	private String contacto;

	@Column(name = "estado", nullable = false)
	private boolean estado;

	@ManyToOne
	@JoinColumn(name = "coddis", nullable = false)
	private DistritoEntity distrito;
}