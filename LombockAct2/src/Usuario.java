import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Usuario {

    private int idUsuario;
    private String nombre;
    private String email;
}
