public abstract class Material implements Catalogable {

    protected String codigo;
    protected String titulo;
    protected int anio;
    protected boolean disponible;

    public Material(String codigo, String titulo, int anio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
        this.disponible = true;
    }


    //GEtts de los atributos
    public String getTitulo() {
        return titulo;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    //implementación
    public String getCodigo(){
        return codigo;
    }

    // Metodo absstracto
    public abstract String getTipo();


    //metodo concreto
    //mostrarInfo() llama a getTipo() — y getTipo() es abstracto. ¿Cómo funciona? En runtime, el objeto
    //siempre es una subclase concreta (Libro o Revista). Java busca el getTipo() de esa subclase
    //específica. Eso es polimorfismo: el método base delega la decisión a quien lo hereda.

    public void mostrarInfo(){
        String estado = disponible? "disponible": "prestado";
        System.out.println("|"+getTipo()+"| "+ titulo + "(" +anio+ ") - "+ estado);
    }
    //aqui el padre llama el metodo de los hios



}
