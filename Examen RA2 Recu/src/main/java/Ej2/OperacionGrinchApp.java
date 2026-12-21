package Ej2;

public class OperacionGrinchApp {

    public static void main(String[] args) {

        BovedaRegalos boveda = new BovedaRegalos(10);

        // 4 equipos x 3 intentos = 12 intentos para 10 compartimentos
        // Coinciden en los compartimentos 3 y 5, además de varias peticiones de "primero lleno" (-1)
        Thread[] equipos = {
                new Thread(new EquipoGrinch("Grinch-Norte", boveda, new int[]{3, 5, -1})),
                new Thread(new EquipoGrinch("Grinch-Sur", boveda, new int[]{3, -1, 8})),
                new Thread(new EquipoGrinch("Grinch-Este", boveda, new int[]{5, 0, -1})),
                new Thread(new EquipoGrinch("Grinch-Oeste", boveda, new int[]{-1, 9, -1}))
        };

        System.out.println("=== INICIANDO EL SABOTAJE DEL GRINCH EN VILLAQUIÉN (10 COMPARTIMENTOS) ===\n");

        // TODO 1: Iniciar todos los equipos para que actúen de forma concurrente.
        for (Thread equipo : equipos) {
            equipo.start();
        }

        // TODO 2: Esperar a que todos los equipos terminen su trabajo (gestionando interrupciones).
        for (Thread equipo : equipos) {
            try {
                equipo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("La operación ha sido interrumpida.");
            }
        }

        // TODO 3: Imprimir el informe final mostrando:
        // - Regalos intactos que quedan en la bóveda
        // - Total de regalos robados por el Grinch
        System.out.println("\n=== INFORME FINAL ===");
        System.out.println("Regalos intactos: " + boveda.getRegalosIntactos());
        System.out.println("Regalos robados: " + boveda.getRegalosRobados());
    }

}
