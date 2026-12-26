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
public class DetalleVentaDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long numero;
	private double precio;
	private int cantidad;
	private VentaDTO venta;
	private ZapatillaDTO zapatilla;
}