import java.util.ArrayList;

public class Casa {
    private String nombre;
    private ArrayList<personaje> ejercito;

    public Casa(String nombre) {
        this.nombre = nombre;
        this.ejercito = new ArrayList<>();
    }

    public void reclutar(personaje p) {
        if (ejercito.size() < 5) ejercito.add(p);
    }

    public boolean estaVivo() {
        return ejercito.stream().anyMatch(personaje::estaVivo);
    }

      public ArrayList<personaje> obtenerGuerrerosVivos() {
        ArrayList<personaje> vivos = new ArrayList<>();
        for (personaje p : ejercito) {
            if (p.estaVivo()) vivos.add(p);
        }
        return vivos;
    }

    public String getNombre() { return nombre; }
    public ArrayList<personaje> getEjercito() { return ejercito; }
}