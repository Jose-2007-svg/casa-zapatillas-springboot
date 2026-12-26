package pe.com.casazapatillas.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompraDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long numero;
	private LocalDateTime fecha;
	private boolean estado;
	private ProveedorDTO proveedor;
	private EmpleadoDTO empleado;
}