package Main;

import ej4.Combo;
import ej4.ComboBase;
import ej4.ComboFamiliar;
import ej4.MenuBuilder;

public class Main_ej4 {
    public static void main(String[] args) {
        MenuBuilder menu1 = new MenuBuilder(new ComboBase());
        MenuBuilder menu2 = new MenuBuilder(new ComboFamiliar());

        Combo combo1 = menu1.conCarneExtra().conPapasExtra().build();

        Combo combo2 = menu2.conQuesoExtra().conTomateExtra().build();

        System.out.println("descripcion y precio del pedido 1: " + combo1.descripcion() + "\n" + combo1.precio() + "\n");
        System.out.println("descripcion y precio del pedido 2: " + combo2.descripcion() + "\n" + combo2.precio());
    }
}
