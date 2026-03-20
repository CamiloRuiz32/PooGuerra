public class Curador extends personaje {
    public Curador(String nombre, int puntosDeVida, int nivelAtaque) {
        super(nombre, puntosDeVida, nivelAtaque);
    }

    @Override
    public int atacar() {
     
        return 0;
    }

    public void curar(personaje aliado) {
        int cantidadCuracion = getNivelAtaque() + 10;
        aliado.setPuntosDeVida(aliado.getPuntosDeVida() + cantidadCuracion);
        System.out.println(getNombre() + " cura a " + aliado.getNombre() + " por " + cantidadCuracion + " puntos.");
    }
}