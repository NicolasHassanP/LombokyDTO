import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Producto p1 = Producto.builder()
                .codigo("123")
                .nombre("TecladoRedragon")
                .proveedor("Nicolas")
                .precio(30000.00)
                .build();

        Producto p2 = Producto.builder()
                .codigo("456")
                .nombre("CamperaGAP")
                .proveedor("Andres")
                .precio(24000.00)
                .build();

        Producto.ProductoRecord pr1 = new Producto.ProductoRecord("789", "Bombilla Alpaca", 4500.00);
        Producto.ProductoRecord pr2 = new Producto.ProductoRecord("102", "Taza de cerámica", 6000.00);

        Producto.ProductoRecord pr3 = new Producto.ProductoRecord(p1);
        Producto.ProductoRecord pr4 = new Producto.ProductoRecord(p2);

        List<Producto.ProductoRecord> listaRecord = new ArrayList<>();
        listaRecord.add(pr1);
        listaRecord.add(pr2);
        listaRecord.add(pr3);
        listaRecord.add(pr4);

        System.out.println("Productos: ");
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("\nProductosRecord");
        listaRecord.forEach(System.out::println);
    }
}