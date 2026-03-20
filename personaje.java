
public abstract class personaje {
    private String nombre;
    private int puntosDeVida;
    private int nivelAtaque;

    public personaje(String nombre, int puntosDeVida, int nivelAtaque) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.nivelAtaque = nivelAtaque;
    }

    public String getNombre() { return nombre; }
    public int getPuntosDeVida() { return puntosDeVida; }
    public void setPuntosDeVida(int puntosDeVida) { this.puntosDeVida = puntosDeVida; }
    public int getNivelAtaque() { return nivelAtaque; }

    public boolean estaVivo() { return puntosDeVida > 0; }

    public abstract int atacar();
}
