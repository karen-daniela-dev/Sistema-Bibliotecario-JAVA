public class Revista extends Material {
    //1. atributos propios
    private int ediccion;
    private String tematica ;

    //2. contructor: inicializar todos los atributos
    public Revista(String codigo, String titulo, int anio, int ediccion, String tematica) {
        super(codigo, titulo, anio);
        this.ediccion = ediccion;
        this.tematica = tematica;
    }
    //3. implementar metodos abtractos del padre
    //Aqui ocurre el polimorfismo
    @Override
    public String getTipo() {
        return "Revista";
    }
}
