public class Main {
    public static void main(String[] args) {

        Persona p1 = new Persona("Nicolas", 23);
        System.out.println("Nombre: " + p1.getNombre() + ", Edad: " + p1.getEdad());

        Persona p2 = new Persona();
        p2.setNombre("Nicolas");
        p2.setEdad(23);
        System.out.println("Nombre: " + p2.getNombre() + ", Edad: " + p2.getEdad());

    }
}