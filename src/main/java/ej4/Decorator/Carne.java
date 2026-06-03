package ej4.Decorator;

import ej4.Combo;

public class Carne extends AdicionalesDecorator {
    private double precio;
    private String descripcion;

    public Carne(Combo combo) {
        super(combo);
        this.precio = 2000;
        this.descripcion = "con un medallon extra ";
    }

    @Override
    public String descripcion() {
        return combo.descripcion() + descripcion;
    }

    @Override
    public double precio() {
        return combo.precio() + precio;
    }
}
