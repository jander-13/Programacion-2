package EjerciciosRepaso;

import java.util.concurrent.CountDownLatch;

public class CargaVideojuego {

    /* Cuenta Atrás (CountDownLatch) */

    static void main(String[] args) throws InterruptedException {

        // 1. Creamos la cuenta atrás con valor 3: uno por cada subsistema que debe cargar
        // antes de que la partida pueda comenzar.
        CountDownLatch latch = new CountDownLatch(3);

        // 2. Lanzamos los 3 subsistemas en hilos distintos con distintos tiempos de carga.
        lanzarSubsistema("Mapa", 2000, latch);
        lanzarSubsistema("Audio", 1000, latch);
        lanzarSubsistema("Red", 1500, latch);

        System.out.println("[SISTEMA] Esperando a que carguen los subsistemas...");

        // 3. El hilo 'main' se queda bloqueado aquí hasta que el contador del latch llegue a 0
        // (es decir, hasta que los 3 subsistemas hayan llamado a countDown()).
        latch.await();

        // 4. Una vez que los 3 han terminado, se desbloquea 'main' y arranca la partida.
        System.out.println("=== ¡PARTIDA INICIADA! ===");
    }

    private static void lanzarSubsistema(String nombre, int tiempoCarga, CountDownLatch latch) {
        new Thread(() -> {
            try{

                // Simulamos el tiempo de carga de este subsistema.
                Thread.sleep(tiempoCarga);
                System.out.println("[OK] Subsistema '" + nombre + "' cargado.");
            } catch (InterruptedException e){

                // Restauramos el estado de interrupción si el hilo se interrumpe mientras duerme.
                Thread.currentThread().interrupt();
            } finally {

                // 5. Restamos 1 a la cuenta atrás SIEMPRE al salir (haya ido bien o haya habido error),
                // para evitar que el hilo principal se quede bloqueado para siempre.
                latch.countDown();
            }
        }).start();
    }
}
