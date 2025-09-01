public class Main {
    public static void main(String[] args) {

        Usuario usuario1 = Usuario.builder()
                .idUsuario(1)
                .nombre("Nicolas")
                .email("nikohassanpv@gmail.com")
                .build();

        Usuario usuario2 = Usuario.builder()
                .idUsuario(2)
                .nombre("Andres")
                .email("andreshassanpv@gmail.com")
                .build();

        System.out.println(usuario1);
        System.out.println(usuario2);

        //muestra por consola gracias a ToString de @Data
    }
}