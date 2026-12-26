package pe.com.casazapatillas.dto;

import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZapatillaDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private long codigo;
	private String nombre;
	private String descripcion;
	private LocalDate fechaIngreso;
	private double precioVenta;
	private double precioCompra;
	private int stock;
	private boolean estado;
	private CategoriaDTO categoria;
	private MarcaDTO marca;
	private TallaDTO talla;
	private ColorDTO color;
}