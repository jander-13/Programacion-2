package Ej1;

import java.util.Set;
import java.util.concurrent.*;

public class CentralTrineo {
    // TODO 1: Declarar e inicializar:
    // - rampaTrineo --> ColaBloqueante con capacidad máxima para 3 sacos de regalos
    private final BlockingQueue<SacoRegalos> rampaTrineo = new ArrayBlockingQueue<>(3);

    // - ninosAtendidos --> Guarda los id de los niños ya atendidos sin repetición
    private final Set<String> ninosAtendidos = new CopyOnWriteArraySet<String>();

    // - mesaPolvoMagico --> Solo puede haber 2 permisos de manera simultánea
    private final Semaphore mesaPolvoMagico = new Semaphore(2);

    public boolean registrarNino(String idNino) {
        // TODO 2: Si ninosAtendidos ya contiene idNino, devolver false.
        // Si no lo contiene, añadirlo a ninosAtendidos y devolver true.
        if (ninosAtendidos.contains(idNino)) {
            return false;
        }
        ninosAtendidos.add(idNino);
        return true;
    }

    public void prepararSaco(SacoRegalos saco, String nombreElfo) throws InterruptedException {
        // TODO 3: Simular la preparación tardando (numRegalos() * 100) ms.
        // Si requiereMagia es true, adquirir un permiso de mesaPolvoMagico antes
        // y liberarlo SIEMPRE en un bloque finally.
        // Imprimir traza de inicio y fin de preparación.
        mesaPolvoMagico.acquire();
        try{
            System.out.println("Elfo " + nombreElfo + " está preparando el saco: " + saco);
            Thread.sleep(saco.getNumRegalos() * 100);
            System.out.println("Elfo " + nombreElfo + " ha terminado de preparar el saco: " + saco);
        } finally {
            mesaPolvoMagico.release();
        }
    }

    public void subirSacoAlTrineo(SacoRegalos saco) throws InterruptedException {
        // TODO 4: Depositar el saco en rampaTrineo bloqueando si está llena
        // e imprimir traza indicando que el saco ya está en la rampa.
        rampaTrineo.put(saco);
        System.out.println("Saco de regalos depositado en la rampa del trineo.");

    }

    public SacoRegalos estibarSiguienteSaco() throws InterruptedException {
        // TODO 5: Extraer un saco de rampaTrineo esperando máximo 2 segundos
        // Devolverá null si pasa el tiempo y no llegan más sacos.
        return rampaTrineo.poll(2, TimeUnit.SECONDS);
    }

    public int getTotalNinosAtendidos() {
        // TODO 6: Devolver el total de elementos en ninosAtendidos
        return ninosAtendidos.size();
    }

    public String getNumNinosUnicos() {
        return String.valueOf(ninosAtendidos.size());
    }
}
