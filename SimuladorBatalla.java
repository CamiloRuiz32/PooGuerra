import java.util.ArrayList;
import java.util.Random;

public class SimuladorBatalla {
    public static void main(String[] args) {
        Casa stark = new Casa("Stark");
        Casa targaryen = new Casa("Targaryen");

     
        stark.reclutar(new Caballero("Jon Nieve", 100, 20));
        stark.reclutar(new Arquero("Arya Stark", 80, 15));
        stark.reclutar(new Curador("Samwell Tarly", 70, 10));

        targaryen.reclutar(new JineteDeDragones("Daenerys", 150, 25));
        targaryen.reclutar(new Soldado("Drogo", 90, 18));

        System.out.println("--- ¡COMIENZA LA GUERRA POR EL TRONO DE HIERRO! ---");

        Random r = new Random();
        int ronda = 1;

         while (stark.estaVivo() && targaryen.estaVivo()) {
            System.out.println("\n--- Ronda de Ataques #" + ronda + " ---");

            ejecutarTurno(stark, targaryen, r);
            ejecutarTurno(targaryen, stark, r);

            mostrarEstado(stark);
            mostrarEstado(targaryen);

            ronda++;
        }

        System.out.println("\n--- FIN DE LA GUERRA ---");
        if (stark.estaVivo()) {
            System.out.println("¡Los Stark reclaman el Trono!");
        } else {
            System.out.println("¡Los Targaryen dominan con fuego y sangre!");
        }
    }

     private static void ejecutarTurno(Casa atacante, Casa defensor, Random r) {
        for (personaje p : atacante.obtenerGuerrerosVivos()) {
            if (p instanceof Curador) {
                ArrayList<personaje> aliados = atacante.obtenerGuerrerosVivos();
                personaje aliado = aliados.get(r.nextInt(aliados.size()));
                ((Curador)p).curar(aliado);
            } else {
                ArrayList<personaje> enemigos = defensor.obtenerGuerrerosVivos();
                if (!enemigos.isEmpty()) {
                    personaje objetivo = enemigos.get(r.nextInt(enemigos.size()));
                    int daño = p.atacar();
                    objetivo.setPuntosDeVida(objetivo.getPuntosDeVida() - daño);
                    System.out.println("[" + atacante.getNombre() + "] " + p.getNombre() +
                            " ataca a " + objetivo.getNombre() + " y le hace " + daño +
                            " de daño. Vida restante: " + objetivo.getPuntosDeVida());
                }
            }
        }
    }


    private static void mostrarEstado(Casa casa) {
        System.out.println("\n--- Estado de " + casa.getNombre() + " ---");
        for (personaje p : casa.getEjercito()) {
            System.out.println("- " + p.getNombre() + ": " + p.getPuntosDeVida() + " PV");
        }
    }
}