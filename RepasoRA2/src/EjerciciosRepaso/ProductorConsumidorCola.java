package EjerciciosRepaso;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProductorConsumidorCola {
    public static void main(String[] args) {

        // 1. Creamos una cola hilo-segura con capacidad máxima de 2 elementos.
        // No necesitamos synchronized ni wait/notify porque BlockingQueue ya lo gestiona.
        BlockingQueue<Integer> cola = new ArrayBlockingQueue<>(2);

        // Hilo Productor
        // 2. Hilo Productor: genera 6 números (del 1 al 6) cada 300 ms.
        Thread productor = new Thread(() -> {
            try {
                for (int i = 1; i <= 6; i++) {

                    // Simulamos que producir un elemento tarda 300 ms.
                    Thread.sleep(300);
                    System.out.println("[PRODUCTOR] Intentando insertar: " + i);

                    // put() inserta el elemento; si la cola ya tiene 2 elementos,
                    // este hilo se queda bloqueado aquí hasta que el consumidor saque alguno.
                    cola.put(i);
                    System.out.println("[PRODUCTOR] Insertado: " + i + " (Elementos en cola: " + cola.size() + ")");
                }
            } catch (InterruptedException e) {

                // Buena práctica: restauramos el estado de interrupción si se interrumpe el hilo.
                Thread.currentThread().interrupt();
            }
        });

        // Hilo Consumidor
        // 3. Hilo Consumidor: extrae 6 elementos cada 1000 ms (va más lento que el productor).
        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 1; i <= 6; i++) {

                    // Simulamos que consumir/procesar cada elemento tarda 1000 ms.
                    Thread.sleep(1000);

                    // take() extrae y borra el primer elemento; si la cola está vacía, espera aquí.
                    int dato = cola.take();
                    System.out.println("   --> [CONSUMIDOR] Extraído y procesado: " + dato);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // 4. Arrancamos ambos hilos de forma concurrente.
        productor.start();
        consumidor.start();
    }
}
