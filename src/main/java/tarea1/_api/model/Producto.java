package tarea1._api.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "productos")
public class Producto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message = "No puede estar vacio el nombre")
	private String nombre;
	
	private String descripcion;
	
	@NotNull(message = "Precio a elegir")
	@Positive(message = "Precio mayor a 0 obligatorio")
	private Double precio;
	@NotNull(message = "Stock obligatorio")
	@Min(value = 0, message = "debe ser positivo el stock")
	private Integer stock;
	
	// Constructor a crear
	public Producto() {
		
	
	}
	
	// Constructor con los datos
	public Producto (String nombre, String descripcion, Double precio, Integer stock) {
	this.nombre = nombre;
	this.descripcion = descripcion;
	this.precio = precio;
	this.stock = stock;
	
}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}


}
