package ej4.Decorator;

import ej4.Combo;

public class Tomate extends AdicionalesDecorator {
    private double precio;
    private String descripcion;

    public Tomate(Combo combo) {
        super(combo);
        this.precio = 500;
        this.descripcion = "con un exra de tomate ";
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
