import java.util.Random;

public class Arquero extends personaje {
    public Arquero(String nombre, int puntosDeVida, int nivelAtaque) {
        super(nombre, puntosDeVida, nivelAtaque);
    }

    @Override
    public int atacar() {
        Random r = new Random();
        return getNivelAtaque() + r.nextInt(8) + 1;
    }
}