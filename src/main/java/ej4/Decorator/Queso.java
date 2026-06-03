package ej4.Decorator;

import ej4.Combo;

public class Queso extends AdicionalesDecorator {
    private double precio;
    private String descripcion;

    public Queso(Combo combo) {
        super(combo);
        this.precio = 1000;
        this.descripcion = "con un extra de queso ";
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
