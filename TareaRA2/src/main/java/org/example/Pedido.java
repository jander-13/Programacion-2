package org.example;

import java.util.Objects;

public class Pedido {
    private final String idPedido;
    private final String destino;

    public Pedido(String idPedido, String destino) {
        this.idPedido = idPedido;
        this.destino = destino;
    }

    public String getIdPedido() { return idPedido; }
    public String getDestino() { return destino; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(idPedido, pedido.idPedido);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPedido);
    }

    @Override
    public String toString() {
        return "Pedido[" + idPedido + " -> " + destino + "]";
    }
}
