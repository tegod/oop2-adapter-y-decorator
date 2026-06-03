package ej4;

import ej3.Exportador;

public class ComboBase implements Combo {
    private double precio;
    private String descripcion;

    public ComboBase() {
        this.precio = 9000;
        this.descripcion = "combo base ";
    }

    @Override
    public String descripcion() {
        return descripcion;
    }

    @Override
    public double precio() {
        return precio;
    }
}
