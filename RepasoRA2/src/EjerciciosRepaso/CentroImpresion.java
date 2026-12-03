package EjerciciosRepaso;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CentroImpresion {

    /* Pool de Hilos (ExecutorService + FixedThreadPool) */
    public static void main(String[] args) {

        // 1. Creamos un "pool" (grupo) con exactamente 3 hilos fijos (las 3 impresoras).
        // Estos 3 hilos se van a reutilizar para todas las tareas; no se crean más.
        ExecutorService impresoras = Executors.newFixedThreadPool(3);

        // 2. Lanzamos las 8 tareas de impresión ("Doc_1" hasta "Doc_8").
        for (int i = 1; i <= 8; i++) {

            // Guardamos el nombre en una variable 'final' para poder usarla dentro de la lambda.
            final String documento = "Doc_" + i;

            // 3. Enviamos la tarea al pool con submit().
            // Los 3 primeros documentos entran directo; los 5 restantes esperan en una cola interna.
            impresoras.submit(() -> {

                // Obtenemos el nombre del hilo del pool que ha cogido este documento.
                String hilo = Thread.currentThread().getName();
                System.out.println("[" + hilo + "] Imprimiendo " + documento + "...");
                try {

                    // Simulamos que imprimir tarda 1 segundo (el hilo pasa a estado TIMED_WAITING).
                    Thread.sleep(1000);
                } catch (InterruptedException e) {

                    // Buena práctica de examen: si interrumpen el hilo mientras duerme,
                    // volvemos a marcar su bandera de interrupción para no perder el aviso.
                    Thread.currentThread().interrupt();
                }
                // Cuando acaba el segundo, este hilo queda libre y coge el siguiente de la cola.
                System.out.println("[" + hilo + "] Finalizado " + documento);
            });
        }

        // 4. Cerramos la recepción de tareas: el pool no acepta más submit(),
        // pero termina todo lo que ya tiene en marcha o en cola. (Si olvidas esto, el programa no acaba).
        impresoras.shutdown();
        try {

            // 5. Bloqueamos el hilo 'main' un máximo de 15 segundos esperando a que acaben
            // los 8 documentos antes de seguir con la siguiente línea.
            if (impresoras.awaitTermination(15, TimeUnit.SECONDS)) {
                System.out.println("=== Todas las impresiones finalizadas ===");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

