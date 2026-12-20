package RepasoExamen.Ejercicio1;

import java.util.concurrent.Callable;

/**
 * Hilo trabajador: consume trabajos del servidor y devuelve
 * el total de páginas impresas por esta impresora.
 */

public class Impresora implements Callable<Integer> {

    private final ServidorImpresion servidor;
    private final String nombre;

    public Impresora(ServidorImpresion servidor, String nombre) {
        this.servidor = servidor;
        this.nombre = nombre;
    }

    @Override
    public Integer call(){
        int totalPaginas = 0;
        try{
            TrabajoImpresion trabajo;
            // Termina cuando el servidor devuelve null (2 s sin trabajos)
            while ((trabajo = servidor.obtenerSiguienteTrabajo()) != null){
                System.out.println("[" + nombre + "] Recibido " + trabajo.getIdTrabajo());

                int paginas = servidor.procesarTrabajo(trabajo, nombre);
                totalPaginas += paginas;

                System.out.println("[" + nombre + "] Terminado " + trabajo.getIdTrabajo() + " -> " + paginas + "paginas | acumulado: " + totalPaginas);
            }
            System.out.println("[" + nombre + "] Sin más trabajos. Total: " + totalPaginas + " págs.");

        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println("[" + nombre + "] Interrumpida. Total parcial: " + totalPaginas + " págs.");
        }
        return totalPaginas;
    }
}
