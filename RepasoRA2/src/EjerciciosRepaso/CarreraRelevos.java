package EjerciciosRepaso;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;

public class CarreraRelevos {

    public static void main(String[] args) {

        // 1. Creamos una CyclicBarrier para 4 corredores.
        // El segundo argumento (una lambda/Runnable) se ejecuta automáticamente
        // una sola vez cuando el 4.º corredor llama a await(), justo antes de liberar a todos.
        CyclicBarrier barrera = new CyclicBarrier(4, () ->
                System.out.println("\n--- TODOS HAN LLEGADO AL PUNTO DE CONTROL. ¡SEGUNDA ETAPA! ---\n")
        );

        // 2. Lanzamos 4 hilos (uno por cada corredor).
        for (int i = 1; i <= 4; i++) {
            final int corredor = i;
            new Thread(() -> {
                try {

                    // 3. Primera etapa: tiempo aleatorio entre 500 y 2000 ms (el límite superior es exclusivo, por eso 2001).
                    int tiempoTramo1 = ThreadLocalRandom.current().nextInt(500, 2001);
                    Thread.sleep(tiempoTramo1);
                    System.out.println("Corredor " + corredor + " llegó al punto de control (" + tiempoTramo1 + " ms).");

                    // 4. Punto de encuentro: el hilo espera aquí hasta que los 4 corredores hayan llegado.
                    // Si la barrera se rompe o el hilo se interrumpe, lanza BrokenBarrierException o InterruptedException.
                    barrera.await(); // Espera a los otros 3 corredores

                    // Segunda etapa
                    // 5. Segunda etapa: solo empiezan a correrla cuando los 4 han superado la barrera.
                    int tiempoTramo2 = ThreadLocalRandom.current().nextInt(500, 2001);
                    Thread.sleep(tiempoTramo2);
                    System.out.println("Corredor " + corredor + " cruzó la meta (" + tiempoTramo2 + " ms).");
                } catch (InterruptedException | BrokenBarrierException e) {

                    // Restauramos la bandera de interrupción si ocurre un fallo o interrupción.
                    Thread.currentThread().interrupt();
                }
            }).start();
        }
    }
}
