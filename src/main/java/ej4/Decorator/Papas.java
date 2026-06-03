package ej4.Decorator;

import ej4.Combo;

public class Papas extends AdicionalesDecorator {
    private double precio;
    private String descripcion;

    public Papas(Combo combo) {
        super(combo);
        this.precio = 3000;
        this.descripcion = "mas una porcion de papas ";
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
