package pe.com.casazapatillas.dto.base;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.casazapatillas.dto.DistritoDTO;
import pe.com.casazapatillas.dto.SexoDTO;
import pe.com.casazapatillas.dto.TipoDocumentoDTO;

@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class BaseDTO2 extends BaseDTO {
	private static final long serialVersionUID = 1L;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String numeroDocumento;
	private LocalDate fechaNacimiento;
	private String nacionalidad;
	private String direccion;
	private String telefono;
	private String celular;
	private String correo;
	private DistritoDTO distrito;
	private SexoDTO sexo;
	private TipoDocumentoDTO tipoDocumento;
}