package EjerciciosRepaso;

import java.util.concurrent.Semaphore;

public class PuenteUnCarril {

    /* Semáforo (Semaphore) */

    static void main(String[] args) {

        // 1. Creamos el semáforo con 2 permisos: como máximo 2 coches pueden
        // cruzar el puente al mismo tiempo (el resto esperará en acquire()).
        Semaphore semaforo = new Semaphore(2);

        // 2. Lanzamos 6 hilos que representan a 6 coches llegando a la vez.
        for (int i = 1; i <= 6; i++) {
            final int idCoche = i;
            new Thread(() -> {
                try {

                    // 3. Pedimos un permiso al semáforo antes de entrar al puente.
                    // Si ya hay 2 coches dentro, este hilo se queda esperando aquí.
                    semaforo.acquire();

                    // 4. Ya tenemos permiso: cruzamos el puente durante 1500 ms.
                    System.out.println("Coche " + idCoche + " cruzando el puente...");
                    Thread.sleep(1500);
                    System.out.println("Coche " + idCoche + " ha salido del puente.");
                } catch (InterruptedException e) {

                    // Restauramos la marca de interrupción si el hilo fue interrumpido
                    // mientras esperaba permiso o mientras cruzaba.
                    Thread.currentThread().interrupt();
                } finally {

                    // 5. Liberamos el permiso SIEMPRE que lo hayamos conseguido,
                    // tanto si salió bien como si hubo un error, para que pase el siguiente coche.
                    semaforo.release();
                }
            }).start(); // Arrancamos el hilo de verdad (nunca llamar a .run() directamente).
        }
    }
}
