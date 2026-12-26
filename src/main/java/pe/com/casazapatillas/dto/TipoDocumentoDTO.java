package pe.com.casazapatillas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.casazapatillas.dto.base.BaseDTO;

@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class TipoDocumentoDTO extends BaseDTO {
	private static final long serialVersionUID = 1L;
	private long codigo;
}