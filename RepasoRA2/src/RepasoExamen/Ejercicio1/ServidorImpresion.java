package RepasoExamen.Ejercicio1;

import java.util.Set;
import java.util.concurrent.*;

/**
 * Recurso compartido: encapsula cola, registro de trabajos y semáforo de color.
 */

/*public class ServidorImpresion {

    private static final int CAPACIDAD_COLA = 4;
    private static final int MAX_IMPRESION_COLOR = 2;
    private static final long MS_POR_PAGINA = 100;

    // Búfer acotado: bloquea al productor si está llena
    private final BlockingQueue<TrabajoImpresion> cola = new ArrayBlockingQueue<>(CAPACIDAD_COLA);

    // Registro de trabajos procesados (detecta duplicados)
    private final Set<TrabajoImpresion> procesados = new CopyOnWriteArraySet<>();

    // Máximo 2 impresoras a color simultánea
    private final Semaphore semaforoColor = new Semaphore(MAX_IMPRESION_COLOR);

    /** Deposita el trabajo; bloquea si la cola está llena. */
    /*public void enviarTrabajo(TrabajoImpresion t) throws InterruptedException {
        cola.put(t);
    }

    /** Extrae un trabajo esperando como máximo 2 s; null si expira. */
    /*public TrabajoImpresion obtenerSiguienteTrabajo() throws InterruptedException{
        return cola.poll(2, TimeUnit.SECONDS);
    }

    /** Número de trabajos únicos registrados. */
    /*public int getTotalTrabajosUnicos(){
        return cola.size();
    }

    /**
     * Procesa un trabajo y devuelve las páginas impresas (0 si es duplicado).
     */
    /*public int procesarTrabajo(TrabajoImpresion t, String nombreImpresora) throws InterruptedException {

        // add() es atómico: devuelve false si ya existía
        if (!procesados.add(t)) {
            System.out.println("[" + nombreImpresora + "] AVISO: trabajo duplicado " + t.getIdTrabajo() + ", se ignora.");
            return 0;
        }

        if(t.isRequiereColor()){
            semaforoColor.acquire();
            try {
                imprimir(t, nombreImpresora, "COLOR");
            } finally {
                semaforoColor.release();
            }
        } else {
            imprimir(t, nombreImpresora, "B/N");
        }
        return t.getPaginas();
    }

    private void imprimir(TrabajoImpresion t, String impresora, String modo) throws InterruptedException {
        System.out.println("[" + impresora + "] Imprimiendo " + t.getIdTrabajo() + " (" + t.getPaginas() + " paginas, " + modo + ")");
        Thread.sleep(t.getPaginas() * MS_POR_PAGINA);
    }
}*/
