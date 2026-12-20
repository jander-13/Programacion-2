package RepasoExamen.Ejercicio2;

public class SimuladorCine {
    public static void main(String[] args) throws InterruptedException {
        SalaCine sala = new SalaCine(10);

        Thread[] canales = {
                new Thread(new CanalVenta("Web",      sala, new int[]{2, 5, -1}), "Web"),
                new Thread(new CanalVenta("Taquilla", sala, new int[]{2, 7, -1}), "Taquilla"),
                new Thread(new CanalVenta("App",      sala, new int[]{5, 12, -1}), "App")
        };

        for (Thread t : canales) t.start();
        for (Thread t : canales) t.join();

        System.out.println("Butacas libres al final: " + sala.getButacasLibres());
    }
}
