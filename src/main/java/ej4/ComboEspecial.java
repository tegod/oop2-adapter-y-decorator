package ej4;

public class ComboEspecial implements Combo {
    private double precio;
    private String descripcion;

    public ComboEspecial() {
        this.precio = 110000;
        this.descripcion = "combo especial ";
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
