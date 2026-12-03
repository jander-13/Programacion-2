package EjerciciosRepaso;


public class ContadorAislado {

    /* Memoria Aislada por Hilo (ThreadLocal) */

    // 1. Creamos la variable ThreadLocal estática.
    // Cada hilo que acceda a ella tendrá su propia copia independiente,
    // inicializada en 0 cuando ese hilo lea/escriba por primera vez.
    private static final ThreadLocal<Integer> contadorPrivado = ThreadLocal.withInitial(() -> 0);

    public static void main(String[] args) {

        // 2. Definimos la tarea que ejecutará cada hilo (4 vueltas).
        Runnable tarea = () -> {
            String nombre = Thread.currentThread().getName();
            for (int i = 0; i < 4; i++) {

                // 3. Leemos el valor privado de ESTE hilo, le sumamos 1 y lo guardamos
                // de nuevo en su propia copia (sin afectar a los demás hilos).
                contadorPrivado.set(contadorPrivado.get() + 1);

                // Mostramos el contador propio de este hilo tras el incremento.
                System.out.println(nombre + " -> valor de su contador privado: " + contadorPrivado.get());
                try {

                    // Pequeña pausa de 200 ms para alternar mejor entre hilos en consola.
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            // 4. Limpiamos la entrada de este hilo al terminar su trabajo.
            contadorPrivado.remove(); // Buena práctica de limpieza
        };

        // 5. Lanzamos 3 hilos distintos con nombres claros.
        // Cada uno contará de 1 a 4 por su cuenta sin pisarse entre ellos.
        new Thread(tarea, "Hilo-A").start();
        new Thread(tarea, "Hilo-B").start();
        new Thread(tarea, "Hilo-C").start();
    }
}
