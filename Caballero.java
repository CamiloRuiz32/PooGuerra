import java.util.Random;

public class Caballero extends personaje {
    public Caballero(String nombre, int puntosDeVida, int nivelAtaque) {
        super(nombre, puntosDeVida, nivelAtaque);
    }

    @Override
    public int atacar() {
        Random r = new Random();
       
        if (r.nextInt(100) < 25) {
            return getNivelAtaque() * 2 + 5; 
        }
     
        return getNivelAtaque() + 3;
    }
}