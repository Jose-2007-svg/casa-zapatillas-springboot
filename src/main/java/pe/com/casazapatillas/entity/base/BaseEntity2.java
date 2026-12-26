package pe.com.casazapatillas.entity.base;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.casazapatillas.entity.DistritoEntity;
import pe.com.casazapatillas.entity.SexoEntity;
import pe.com.casazapatillas.entity.TipoDocumentoEntity;

@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
public class BaseEntity2 extends BaseEntity {
	private static final long serialVersionUID = 1L;

	@Column(name = "apellidopaterno", length = 40, nullable = false)
	private String apellidoPaterno;

	@Column(name = "apellidomaterno", length = 40, nullable = false)
	private String apellidoMaterno;

	@Column(name = "numerodocumento", length = 15, nullable = false)
	private String numeroDocumento;

	@Column(name = "fechanacimiento", nullable = false)
	private LocalDate fechaNacimiento;

	@Column(name = "nacionalidad", length = 50, nullable = false)
	private String nacionalidad;

	@Column(name = "direccion", length = 200, nullable = false)
	private String direccion;

	@Column(name = "telefono", length = 15, nullable = false)
	private String telefono;

	@Column(name = "celular", length = 15, nullable = false)
	private String celular;

	@Column(name = "correo", length = 100, nullable = false)
	private String correo;

	@ManyToOne
	@JoinColumn(name = "coddis", nullable = false)
	private DistritoEntity distrito;

	@ManyToOne
	@JoinColumn(name = "codsex", nullable = false)
	private SexoEntity sexo;

	@ManyToOne
	@JoinColumn(name = "codtipd", nullable = false)
	private TipoDocumentoEntity tipoDocumento;
}