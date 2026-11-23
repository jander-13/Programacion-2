package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProcesamientoPedidos {

    public static void main(String[] args) {
        int numOperarios = 3;
        PlantaLogistica planta = new PlantaLogistica(numOperarios);

        // Lista de pedidos entrantes (OJO: PED-002 está duplicado a propósito)
        Pedido[] pedidosEntrantes = {
            new Pedido("PED-001", "Madrid"),
            new Pedido("PED-002", "Valencia"),
            new Pedido("PED-003", "Sevilla"),
            new Pedido("PED-002", "Valencia (Duplicado)"),
            new Pedido("PED-004", "Bilbao"),
            new Pedido("PED-005", "Murcia")
        };

        System.out.println("=== APERTURA DE PLANTA LOGÍSTICA ===\n");

        // TODO 8: Crear un ExecutorService con un pool fijo de 'numOperarios' hilos
        // y lanzar las tareas de los 3 operarios.
        ExecutorService pool = Executors.newFixedThreadPool(numOperarios);
        for (int i = 0; i < numOperarios; i++) {
            pool.execute(new Operario(planta));
        }

        // TODO 9: Recorrer el array 'pedidosEntrantes' e introducirlos en la planta
        // usando recibirPedidoEnCinta(p) (con un pequeño sleep de 200ms entre llegadas).
        try{
            for(Pedido p : pedidosEntrantes) {
                planta.recibirPedidoEnCinta(p);
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Recepcion de pedidos interrumpida.");
        }

        // TODO 10: Esperar el cierre de la planta (CountDownLatch), apagar ordenadamente
        // el ExecutorService y mostrar el total de pedidos únicos procesados.
        try{
            planta.esperarCierrePlanta();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Espera de cierre de planta interrumpida.");
        } finally{
            pool.shutdown();
        }

        System.out.println("\n === PLANTA CERRADA ===");
        System.out.println("Total de pedidos únicos procesados: " + planta.getTotalPedidosUnicos());
    }
}
