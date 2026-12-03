package EjerciciosRepaso;

public class AutoguardadoDaemon {

    /* Hilo Demonio (setDaemon) */

    public static void main(String[] args) throws InterruptedException {

        // 1. Creamos el hilo de autoguardado con un bucle infinito.
        // Como será un hilo demonio, la JVM lo cortará automáticamente cuando acaben los hilos normales.
        Thread hiloAutoguardado = new Thread(() -> {
            while (true) {
                try {

                    // Esperamos 800 ms entre cada copia de seguridad (estado TIMED_WAITING).
                    Thread.sleep(800);
                    System.out.println("[AUTOGUARDADO] Copia de seguridad realizada...");
                } catch (InterruptedException e) {

                    // Si el hilo es interrumpido mientras duerme, restauramos la marca y salimos del bucle.
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        // 2. IMPORTANTE: hay que marcarlo como demonio ANTES de llamar a start().
        // Si lo haces después de start(), Java lanza IllegalThreadStateException.
        hiloAutoguardado.setDaemon(true);

        // 3. Arrancamos el hilo demonio en segundo plano.
        hiloAutoguardado.start();

        // 4. El hilo 'main' (que es un hilo de usuario/no demonio) trabaja 3 segundos (3000 ms).
        System.out.println("[APP] Trabajando en la aplicación principal...");
        Thread.sleep(3000);

        // 5. Al terminar 'main' y no quedar más hilos de usuario vivos,
        // el programa finaliza y el demonio se detiene sin quedarse colgado.
        System.out.println("[APP] Cerrando aplicación.");
    }
}
