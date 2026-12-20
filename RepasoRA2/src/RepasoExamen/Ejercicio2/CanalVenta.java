package RepasoExamen.Ejercicio2;

public class CanalVenta implements Runnable {
    private final String nombre;
    private final SalaCine sala;
    private final int[] peticiones; // -1 = "cualquier butaca libre"

    public CanalVenta(String nombre, SalaCine sala, int[] peticiones) {
        this.nombre = nombre;
        this.sala = sala;
        this.peticiones = peticiones;
    }

    @Override
    public void run() {
        int vendidas = 0;
        for (int peticion : peticiones) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("[" + nombre + "] Interrumpido, deja de vender.");
                break;
            }
            if (peticion == -1) {
                if (sala.reservarPrimeraLibre(nombre) != -1) {
                    vendidas++;
                }
            } else {
                if (sala.reservarButaca(peticion, nombre)) {
                    vendidas++;
                }
            }
        }
        System.out.println("[" + nombre + "] Fin. Entradas vendidas: " + vendidas);
    }
}
