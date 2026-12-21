package Ej2;

public class BovedaRegalos {

    // TODO 1: Declarar los atributos necesarios:
    // - Array para representar el estado de los compartimentos (true = lleno, false = vacío)
    // - Contadores para los regalos intactos y los regalos robados
    private boolean [] compartimentos;
    private int regalosIntactos;
    private int regalosRobados;

    public BovedaRegalos(int capacidad) {
        // TODO 2: Inicializar el array con la capacidad recibida (todos llenos al principio)
        // y fijar los valores iniciales de los contadores.
        this.compartimentos = new boolean[capacidad];
        for (int i = 0; i < capacidad; i++) {
            this.compartimentos[i] = true;
        }
        this.regalosIntactos = capacidad;
        this.regalosRobados = 0;
    }

    public boolean robarCompartimento(int numCompartimento, String equipo) throws InterruptedException {
        // TODO 3: Asegurar el acceso exclusivo a este recurso compartido.
        // TODO 4: Validar que numCompartimento está dentro de los límites del array.
        // TODO 5: Simular 50 ms forzando la cerradura.
        // TODO 6: Si el compartimento sigue lleno, marcarlo como vacío, actualizar los contadores,
        // imprimir traza de éxito y devolver true. Si ya estaba vacío, imprimir aviso y devolver false.
        for (int i = 0; i < compartimentos.length && i < numCompartimento; i++) {
            if (numCompartimento < 0 || numCompartimento == i) {
                Thread.sleep(50);
                if (compartimentos[numCompartimento]){
                    compartimentos[numCompartimento] = false;
                    regalosIntactos--;
                    regalosRobados++;
                    System.out.println("El equipo [" + equipo + "] ha robado el compartimento: " + numCompartimento);
                    return true;
                } else {
                    System.out.println("El equipo [" + equipo + "] ha intentado robar el compartimiento: " + numCompartimento);
                    return false;
                }
            }
        }
        return false;
    }

    public int robarPrimeroLleno(String equipo) throws InterruptedException {
        // TODO 7: Asegurar el acceso exclusivo a este recurso compartido.
        // TODO 8: Recorrer el array desde la posición 0 buscando el primer compartimento lleno.
        // Si se encuentra: simular 50 ms, marcarlo como vacío, actualizar los contadores,
        // imprimir traza y devolver su índice.
        // Si no quedan compartimentos llenos, devolver -1.
        for (int i = 0; i < compartimentos.length; i++) {
            if (compartimentos[i]) {
                Thread.sleep(50);
                compartimentos[i] = false;
                regalosIntactos--;
                regalosRobados++;
                System.out.println("El equipo [" + equipo + "] ha robado el primer compartimento lleno: " + i + ".");
                return i;
            }
        }
        return -1;
    }

    public int getRegalosIntactos() {
        // TODO 9: Devolver de forma segura el contador de regalos intactos.
        return regalosIntactos;
    }

    public int getRegalosRobados() {
        // TODO 10: Devolver de forma segura el contador de regalos robados.
        return regalosRobados;
    }

}
