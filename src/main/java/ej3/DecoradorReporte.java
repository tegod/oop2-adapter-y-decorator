package ej3;

public abstract class DecoradorReporte implements Exportador {
    public Exportador exportador;

    public DecoradorReporte(Exportador exportador) {
        this.exportador = exportador;
    }
}
