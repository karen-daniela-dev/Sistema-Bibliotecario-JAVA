import java.util.*;
import java.util.regex.MatchResult;

public class SistemaBiblioteca {


    private Map<String, Material> catalogo = new HashMap<>();
    private Map<String, List<String>> listaEpera = new HashMap<>();
    private Set<String> miembros = new HashSet<>();

    public void registrarMaterial(Material material) {
        if (catalogo.containsKey(material.getCodigo())) {
            System.out.println("ya existe ");
            return;
        }
        catalogo.put(material.getCodigo(), material);
//        System.out.println("material registrado");

    }

    public Material buscarMaterial(String codigo) {
        Material material = catalogo.get(codigo);
        if (material != null) {
            material.mostrarInfo();
            return material;

        } else {
            System.out.println("No encontrado: " + codigo);
            return null;
        }

    }

    public void mostrarCatalogo() {
        catalogo.forEach((codigo, material) -> material.mostrarInfo());
    }

    public void agregarEspera(String codigoMaterial, String user) {

        if (listaEpera.containsKey(codigoMaterial)) {
            listaEpera.get(codigoMaterial).add(user);
        } else {
            List<String> usersLista = new ArrayList<>();
            usersLista.add(user);
            listaEpera.put(codigoMaterial, usersLista);
        }
    }

    public String siguienteEnEpera(String codigoMaterial) {
        if (listaEpera.containsKey(codigoMaterial) && !listaEpera.get(codigoMaterial).isEmpty()) {
            return listaEpera.get(codigoMaterial).remove(0);
        } else {
            System.out.println("nos hay usuarios");
            return null;
        }


    }

    //HashSet
    // no acepta repeticiones
    public void registrarMiembro(String user){
        if(miembros.add(user)){
            System.out.println("se registro");
        }else {
            System.out.println("ta tenia memresi");
        }
    }

    public boolean tieneMembresia(String user){
        return miembros.contains(user); // true or false
    }


}






