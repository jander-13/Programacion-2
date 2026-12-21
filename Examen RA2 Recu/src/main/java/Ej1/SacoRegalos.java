package Ej1;

public class SacoRegalos {
    private final String idNino;
    private final String ciudad;
    private final int numRegalos;
    private final boolean requiereMagia;

    public SacoRegalos(String idNino, String ciudad, int numRegalos, boolean requiereMagia) {
        this.idNino = idNino;
        this.ciudad = ciudad;
        this.numRegalos = numRegalos;
        this.requiereMagia = requiereMagia;
    }

    public String getIdNino() { return idNino; }
    public String getCiudad() { return ciudad; }
    public int getNumRegalos() { return numRegalos; }
    public boolean isRequiereMagia() { return requiereMagia; }

    @Override
    public String toString() {
        return "Saco[" + idNino + " | " + ciudad + " | " + numRegalos + " regalos"
                + (requiereMagia ? " | CON MAGIA]" : " | ESTÁNDAR]");
    }
}
