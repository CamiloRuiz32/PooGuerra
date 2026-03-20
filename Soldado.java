import java.util.Random;

public class Soldado extends personaje {
    public Soldado(String nombre, int puntosDeVida, int nivelAtaque) {
        super(nombre, puntosDeVida, nivelAtaque);
    }

    @Override
    public int atacar() {
       
        Random r = new Random();
        return getNivelAtaque() + r.nextInt(5) + 1;
    }
}