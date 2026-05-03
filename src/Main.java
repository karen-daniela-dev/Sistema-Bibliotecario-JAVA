//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Libro libro1 = new Libro("0", "El tunel", 2008, "saramago", "123-456");
        Libro libro2 = new Libro("1", "la cabaña", 2019, "David", "789-012");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);

        sistema.registrarMaterial(new Libro("BK-001", "python para principiantes", 2008, "Robert Martin", "123-456"));
        sistema.registrarMaterial(new Libro("BK-002", "QA", 2019, "David Thomas", "789-012"));
        sistema.registrarMaterial(new Revista("RV-001", "Science Today", 2024, 15, "Ciencias"));
        sistema.registrarMaterial(new Revista("RV-002", "Tech World", 2023, 8, "Tecnología"));

        System.out.println(" ------CATALOGO");
        sistema.mostrarCatalogo();

        System.out.println("\n-------BÚSQUEDA");
        sistema.buscarMaterial("BK-001");
        sistema.buscarMaterial("BK-00111");
        System.out.println("________________________");
        sistema.buscarMaterial("BK-001").setDisponible(false);
        sistema.buscarMaterial("BK-001");
        sistema.agregarEspera("BK-001","Ana");
        sistema.agregarEspera("BK-001","Maria");
        sistema.agregarEspera("BK-001","Jose");

        System.out.println("Siguiente: " + sistema.siguienteEnEpera("BK-001"));
        System.out.println("Siguiente: " + sistema.siguienteEnEpera("BK-001"));

        System.out.println("\n------- MEMBRESÍAS");
        sistema.registrarMiembro("Ana");
        sistema.registrarMiembro("Carlos");
        sistema.registrarMiembro("Ana"); // duplicado

        System.out.println("¿Ana tiene membresía? " + sistema.tieneMembresia("Ana"));
        System.out.println("¿Pedro tiene membresía? " + sistema.tieneMembresia("Pedro"));


    }
}