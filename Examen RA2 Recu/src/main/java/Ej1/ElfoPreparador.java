package Ej1;

import java.util.concurrent.Callable;

public class ElfoPreparador implements Callable<Integer> {

    private final CentralTrineo central;
    private final String nombreElfo;
    private final SacoRegalos[] sacosAsignados;

    public ElfoPreparador(CentralTrineo central, String nombreElfo, SacoRegalos[] sacosAsignados) {
        this.central = central;
        this.nombreElfo = nombreElfo;
        this.sacosAsignados = sacosAsignados;
    }

    @Override
    public Integer call() {
        int totalRegalos = 0;

        // TODO 1: Recorrer sacosAsignados:
        // - Comprobar si el idNino ya ha sido asignado anteriormente. Si es false, imprimir aviso de duplicado y continuar.
        // - Si es true: preparar el saco y subir el saco al trineo
        //   y sumar el número de regalos al total de regalos.
        try {
            for (int i = 0; i < sacosAsignados.length; i++) {
                if (!central.registrarNino(sacosAsignados[i].getIdNino())) {
                    System.out.println("Elfo " + nombreElfo + ": Saco duplicado para el niño " + sacosAsignados[i].getIdNino() + ". Se ignora.");
                    continue;
                }
                central.prepararSaco(sacosAsignados[i], nombreElfo);
                central.subirSacoAlTrineo(sacosAsignados[i]);
                totalRegalos += sacosAsignados[i].getNumRegalos();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Elfo " + nombreElfo + " interrumpido. Total parcial de regalos: " + totalRegalos);
        }

        // TODO 2: Capturar InterruptedException, restaurar Thread.currentThread().interrupt()
        // y devolver total de regalos.

        return totalRegalos;
    }
}
