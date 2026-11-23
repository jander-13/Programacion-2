package org.example;

// TODO 6: Hacer que esta clase sea ejecutable por un hilo (implementar Runnable)
public class Operario implements Runnable {

    private final PlantaLogistica planta;

    public Operario(PlantaLogistica planta) {
        this.planta = planta;
    }

    // TODO 7: Implementar el método run():
    // - Mientras planta.cogerPedidoDeCinta() devuelva un pedido distinto de null:
    //      * Imprimir qué operario coge qué pedido.
    //      * Llamar a planta.pesarYEtiquetar(...)
    // - Controlar InterruptedException restaurando el estado de interrupción.
    // - En el bloque finally, avisar obligatoriamente a la planta de que este operario terminó su turno.

   @Override
    public void run(){
        String nombre = Thread.currentThread().getName();
        try{
            Pedido p;
            while((p = planta.cogerPedidoDeCinta()) != null){
                System.out.println(nombre + " coge " + p);
                planta.pesarYEtiquetar(p, nombre);
            }
            System.out.println(nombre + " no hay más pedidos, termina su turno.");
        } catch ( InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println(nombre + " interrumpido, termina su turno.");
        } finally{
            planta.notificarFinOperario();
        }
    }
}

