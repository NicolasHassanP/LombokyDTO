import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Producto {

    private String codigo;
    private String nombre;
    private String proveedor;
    private double precio;

    public record ProductoRecord(String codigo, String nombre, double precio){
        public ProductoRecord(Producto producto){
            this(producto.getCodigo(), producto.getNombre(), producto.getPrecio());
        }
    }
}
