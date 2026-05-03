public class Libro extends Material{

    private String autor;
    private String isbn ;


    public Libro(String codigo, String titulo, int anio, String autor, String isbn) {

        //inicialización
        super(codigo, titulo, anio);
        this.autor = autor;
        this.isbn = isbn;
    }

    //Getts


    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    //metodo abstracto del padre, los hijos implemmentan deacuerdo a caracteristicas propias
    @Override
    public String getTipo() {
        return "Libro";
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // imprime info general del padre
        System.out.println("   Autor: " + autor);
        System.out.println("   ISBN: " + isbn);
    }
}
