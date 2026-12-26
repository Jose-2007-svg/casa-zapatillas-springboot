package pe.com.casazapatillas.dto;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long codigo;
	private String razonSocial;
	private String ruc;
	private String direccion;
	private String telefono;
	private String correo;
	private String contacto;
	private boolean estado;
	private DistritoDTO distrito;
}