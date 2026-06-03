package ej4;

public class ComboFamiliar implements Combo {
    private double precio;
    private  String descripcion;

    public ComboFamiliar() {
        this.precio = 15000;
        this.descripcion = "combo familiar ";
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
