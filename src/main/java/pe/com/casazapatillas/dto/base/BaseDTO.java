package pe.com.casazapatillas.dto.base;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private String nombre;
	private boolean estado;
}