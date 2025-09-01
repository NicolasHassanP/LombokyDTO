import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Producto p1 = new Producto("1A2B", "Mate de cuerno", 4500.50, "Nicolas");
        Producto p2 = new Producto("3C4D", "Cuchara de madera", 300.00, "Andres");
        Producto p3 = new Producto("5E6F", "MonitorLG", 140000.00, "Hassan");
        Producto p4 = new Producto("7G8H", "Mouse Hyperx", 40000.00, "Padoan");

        List<ProductoDTO> listaDTO = new ArrayList<>();

        //PRODUCTOS CREADOS DIRECTAMENTE EN LA CLASE PRODUCTOSDTO
        ProductoDTO pdto1 = new ProductoDTO("AAA", "Cuchillo tramontina", 500.00);
        ProductoDTO pdto2 = new ProductoDTO("AAB", "Papel Higienico 20m", 1000.00);

        //AÑADIENDO LOS PRODUCTOS A LA LISTADTO
        listaDTO.add(pdto1);
        listaDTO.add(pdto2);

        //AÑADIENDO LOS PRODUCTOS CON LOS PARAMETROS DE LA CLASE PRODUCTOS A PRODUCTOSDTO
        listaDTO.add(ProductoDTO.fromProducto(p3));
        listaDTO.add(ProductoDTO.fromProducto(p4));

        System.out.println("Productos:");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("\nProductoDTO:");
        listaDTO.forEach(System.out::println);
    }
}
