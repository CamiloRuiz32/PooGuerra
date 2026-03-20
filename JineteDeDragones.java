import java.util.Random;

public class JineteDeDragones extends personaje {
    public JineteDeDragones(String nombre, int puntosDeVida, int nivelAtaque) {
        super(nombre, puntosDeVida, nivelAtaque);
    }

    @Override
    public int atacar() {
        Random r = new Random();
        if (r.nextInt(100) < 30) {
            return 0; 
        }
       
        return getNivelAtaque() * 3;
    }
}