package RepasoExamen.Ejercicio2;

public class SalaCine {
    private final boolean[] butacas; // false = libre, true = ocupada
    private int butacasLibres;

    public SalaCine(int capacidad) {
        this.butacas = new boolean[capacidad];
        this.butacasLibres = capacidad;
    }

    public synchronized boolean reservarButaca(int numButaca, String canal) {
        // 1) Rango válido
        if (numButaca < 0 || numButaca >= butacas.length) {
            System.out.println("[" + canal + "] Butaca " + numButaca + " fuera de rango.");
            return false;
        }

        // 2) Retardo de comprobación bancaria (fuerza el entrelazado)
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + canal + "] Reserva interrumpida.");
            return false;
        }

        // 3) Libre -> ocupar
        if (!butacas[numButaca]) {
            butacas[numButaca] = true;
            butacasLibres--;
            System.out.println("[" + canal + "] Butaca " + numButaca + " reservada con éxito.");
            return true;
        }

        // 4) Ya ocupada
        System.out.println("[" + canal + "] Butaca " + numButaca + " no disponible (ocupada).");
        return false;
    }

    public synchronized int reservarPrimeraLibre(String canal) {
        if (butacasLibres == 0) {
            System.out.println("[" + canal + "] SALA LLENA: no quedan butacas.");
            return -1;
        }
        for (int i = 0; i < butacas.length; i++) {
            if (!butacas[i]) {
                butacas[i] = true;
                butacasLibres--;
                System.out.println("[" + canal + "] Butaca asignada automáticamente: " + i);
                return i;
            }
        }
        return -1;
    }

    public synchronized int getButacasLibres() {
        return butacasLibres;
    }
}
