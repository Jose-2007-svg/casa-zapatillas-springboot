package pe.com.casazapatillas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.casazapatillas.dto.base.BaseDTO2;

@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class EmpleadoDTO extends BaseDTO2 {
	private static final long serialVersionUID = 1L;
	private long codigo;
	private String usuario;
	private String clave;
	private RolDTO rol;
}