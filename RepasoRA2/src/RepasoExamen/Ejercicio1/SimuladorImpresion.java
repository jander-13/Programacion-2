/*package RepasoExamen.Ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class SimuladorImpresion {

    private static final int NUM_IMPRESORAS = 4;
    private static final long PAUSA_ENVIO_MS = 150;

    // Ya viene en tu fichero: NO cambies el array real.
    // Este es solo un ejemplo (constructor supuesto: id, departamento, páginas, color).
    private static final TrabajoImpresion[] trabajosEntrantes = {
            new TrabajoImpresion("T1", "Informatica", 10, false),
            new TrabajoImpresion("T2", "Matematicas", 5, true),
            new TrabajoImpresion("T2", "Matematicas", 5, true)
    };

    public static void main(String[] args) {
        // ---- A partir de aquí (lo que tienes que completar) ----
        ServidorImpresion servidor = new ServidorImpresion();
        ExecutorService pool = Executors.newFixedThreadPool(NUM_IMPRESORAS);
        List<Future<Integer>> resultados = new ArrayList<>();

        // 1) Lanzar las 4 impresoras
        for (int i = 0; i < NUM_IMPRESORAS; i++) {
            resultados.add(pool.submit(new Impresora(servidor, "Impresora-" + i)));
        }

        try{
            for (TrabajoImpresion t : trabajosEntrantes){
                servidor.enviarTrabajo(t);
                Thread.sleep(PAUSA_ENVIO_MS);
            }
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println("Envio interrumpido");
        }

        int totalGlobal = 0;
        for (int i = 0; i < resultados.size(); i++) {
            try{
                int paginas = resultados.get(i).get();
                System.out.println("Impresora-" + (i + 1) + "imprimio " + paginas + " paginas");
                totalGlobal += paginas;
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                System.out.println("Interrumpido esperado a Impresora-" + (i + 1));
                break;
            } catch (ExecutionException e){
                System.out.println("Error en Impresora-" + (i + 1) + ": " + e.getCause());
            }
        }

        pool.shutdown();
        try{
            if (!pool.awaitTermination(5, TimeUnit.SECONDS)){
                pool.shutdownNow();
            }
        } catch (InterruptedException e){
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("======= INFORME FINAL =======");
        System.out.println("Trabajos unicos procesados: " +servidor.getTotalTrabajosUnicos());
        System.out.println("Total global de paginas: " + totalGlobal);



    }

}*/
