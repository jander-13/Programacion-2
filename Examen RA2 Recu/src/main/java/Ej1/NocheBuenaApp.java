package Ej1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class NocheBuenaApp {

    public static void main(String[] args) {
        CentralTrineo central = new CentralTrineo();

        SacoRegalos[] rutaEuropa = {
                new SacoRegalos("NINO-01", "Madrid", 4, true),
                new SacoRegalos("NINO-02", "París", 5, false),
                new SacoRegalos("NINO-03", "Roma", 6, true)
        };

        SacoRegalos[] rutaAmerica = {
                new SacoRegalos("NINO-02", "París", 5, false), // Duplicado entre elfos
                new SacoRegalos("NINO-04", "Lima", 3, true),
                new SacoRegalos("NINO-05", "Bogotá", 4, false)
        };

        SacoRegalos[] rutaAsia = {
                new SacoRegalos("NINO-06", "Tokio", 7, true),
                new SacoRegalos("NINO-05", "Bogotá", 4, false), // Duplicado entre elfos
                new SacoRegalos("NINO-07", "Seúl", 3, false)
        };

        System.out.println("=== OPERACIÓN NOCHEBUENA: CARGA DEL TRINEO ===\n");

        // TODO 1: Crear la estructura para 4 hilos (3 elfos productores y 1 consumidor)
        // y una lista List<Future<Integer>> para guardar los resultados de los 3 elfos.
        ExecutorService pool = Executors.newFixedThreadPool(4);
        List<Future<Integer>> resultados = new ArrayList<>();

        // TODO 2: Enviar a la estructura creada en el TODO 1 la tarea consumidora (Rudolf / Jefe de Carga)
        // que en un bucle se encarga de estibar el siguiente saco mientras no devuelva null,
        // simulando 80 ms de estiba por cada saco e imprimiendo el saco cargado.
        pool.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    SacoRegalos saco;
                    while ((saco = central.estibarSiguienteSaco()) != null) {
                        System.out.println("Rudolf ha estibado el saco: " + saco);
                        Thread.sleep(80);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Rudolf interrumpido.");
                }
            }
        });

        // TODO 3: Enviar con submit(...) los 3 ElfoPreparador (Europa, América, Asia) y guardar sus Future.
        resultados.add(pool.submit(new ElfoPreparador(central, "Europa", rutaEuropa)));
        resultados.add(pool.submit(new ElfoPreparador(central, "América", rutaAmerica)));
        resultados.add(pool.submit(new ElfoPreparador(central, "Asia", rutaAsia)));

        // TODO 4: Recorrer los Future<Integer>, recoger los regalos preparados por cada elfo, imprimirlo y sumar el total global.
        int totalGlobal = 0;
        for (int i = 0; i < resultados.size(); i++) {
            try {
                int regalos = resultados.get(i).get();
                System.out.println("Elfo " + (i + 1) + ": " + regalos + " regalos preparados.");
                totalGlobal += regalos;
            } catch (InterruptedException | ExecutionException e) {
                Thread.currentThread().interrupt();
                System.out.println("Error al obtener el resultado del elfo " + (i + 1));
            }
        }

        // TODO 5: Cerrar ordenadamente la estructura con los 4 hilos,
        // gestionar las interrupciones (InterruptedException y ExecutionException), e imprimir el informe final:
        // - Total de niños únicos atendidos (deben ser 7)
        // - Total global de regalos cargados en el trineo (deben ser 32)
        pool.shutdown();
        try {
            if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("==================================================");
        System.out.println("Informe final:");
        System.out.println("- Total de niños únicos atendidos: " + central.getNumNinosUnicos());
        System.out.println("- Total global de regalos cargados en el trineo: " + totalGlobal);
    }
}
