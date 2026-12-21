package Ej2;

public class EquipoGrinch implements Runnable {

    private final String nombreEquipo;
    private final BovedaRegalos boveda;
    private final int[] objetivos;

    public EquipoGrinch(String nombreEquipo, BovedaRegalos boveda, int[] objetivos) {
        this.nombreEquipo = nombreEquipo;
        this.boveda = boveda;
        this.objetivos = objetivos;
    }

    @Override
    public void run() {
        int botinEquipo = 0;

        // TODO 1: Recorrer el array de objetivos.
        // - Si el objetivo es -1, intentar robar el primero que esté lleno.
        // - En caso contrario, intentar robar el compartimento concreto.
        // - Incrementar botinEquipo únicamente si el robo se ha completado con éxito.
        // - Realizar una pausa de 100 ms tras cada intento.
        try{
            for (int objetivo : objetivos) {
                boolean exito = false;
                if (objetivo == -1) {
                    int compartimentoRobado = boveda.robarPrimeroLleno(nombreEquipo);
                    exito = compartimentoRobado != -1;
                } else {
                    exito = boveda.robarCompartimento(objetivo, nombreEquipo);
                }
                if (exito) {
                    botinEquipo++;
                }
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("El equipo [" + nombreEquipo + "] ha sido interrumpido durante su sabotaje.");
        }

        // TODO 2: Gestionar la posible interrupción del hilo restaurando su estado.

        System.out.println("El equipo [" + nombreEquipo + "] se retira con " + botinEquipo + " regalos.");
    }
}
