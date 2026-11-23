package org.example;

import java.util.Set;
import java.util.concurrent.*;

public class PlantaLogistica {

    // TODO 1: Declarar e inicializar los siguientes recursos concurrentes:
    // - cintaEntrada: BlockingQueue de Pedido con capacidad máxima de 3 elementos.
    // - basculas: Semaphore con 2 permisos disponibles.
    // - registroProcesados: Set concurrente (CopyOnWriteArraySet) para evitar duplicados.
    // - cerrojoFinTurno: CountDownLatch configurado para esperar a los 3 operarios.
    private final BlockingQueue<Pedido> cintaEntrada = new ArrayBlockingQueue<>(3);
    private final Semaphore basculas = new Semaphore(2);
    private final Set<Pedido> registroProcesados = new CopyOnWriteArraySet<>();
    private final CountDownLatch cerrojoFinTurno;

    public PlantaLogistica(int numOperarios) {
        this.cerrojoFinTurno = new CountDownLatch(numOperarios);
    }

    // TODO 2: Implementar el método para depositar un pedido en la cinta (bloqueante si está llena)
    public void recibirPedidoEnCinta(Pedido p) throws InterruptedException {
        cintaEntrada.put(p);
        System.out.println("Pedido recibido en cinta: " + p);

    }

    // TODO 3: Implementar el método para extraer un pedido de la cinta esperando máximo 2 segundos.
    // Si pasan 2 segundos y no hay pedidos, devolverá null.
    public Pedido cogerPedidoDeCinta() throws InterruptedException {
        return cintaEntrada.poll(2, TimeUnit.SECONDS);
    }

    // TODO 4: Simular el paso por la báscula (Sección limitada por el Semáforo)
    // Debe adquirir permiso, simular un trabajo de 800 ms, registrar el pedido en el Set
    // (indicando por consola si se registró OK o si era un pedido DUPLICADO) y liberar el permiso.
    public void pesarYEtiquetar(Pedido p, String nombreOperario) throws InterruptedException {
        basculas.acquire();
        try {
            System.out.println("Bascula" + nombreOperario + "pesa" + p);

            Thread.sleep(800);
            boolean registrado = registroProcesados.add(p);
            if (registrado) {
                System.out.println("Pedido registrado OK: " + p + " por " + nombreOperario);
            } else {
                System.out.println("Pedido DUPLICADO: " + p + " por " + nombreOperario);
            }
        } finally {
            basculas.release();
        }

        
    }

    // TODO 5: Métodos de coordinación de fin de turno para el CountDownLatch
    public void notificarFinOperario() {
        cerrojoFinTurno.countDown();
    }

    public void esperarCierrePlanta() throws InterruptedException {
        cerrojoFinTurno.await();
    }

    public int getTotalPedidosUnicos() {
        return registroProcesados.size();
    }
}
