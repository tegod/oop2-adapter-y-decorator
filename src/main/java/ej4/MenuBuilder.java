package ej4;

import ej4.Decorator.Carne;
import ej4.Decorator.Papas;
import ej4.Decorator.Queso;
import ej4.Decorator.Tomate;

public class MenuBuilder {
    private Combo combo;

    public MenuBuilder(Combo combo) {
        this.combo = combo;
    }

    //me termino gustando mas el hacer el llamado desde el constructor al combo al que se le agreguen cosas.
    //no respeta del todo el patron builder pero me parece una solucion mas eficiente.
    /*public MenuBuilder builderCombo(Combo combo) {
        this.combo = combo;
        return this;
    }*/

    public MenuBuilder conTomateExtra() {
        combo = new Tomate(combo);
        return this;
    }

    public MenuBuilder conPapasExtra() {
        combo = new Papas(combo);
        return this;
    }

    public MenuBuilder conCarneExtra() {
        combo = new Carne(combo);
        return this;
    }

    public MenuBuilder conQuesoExtra() {
        combo = new Queso(combo);
        return this;
    }

    public Combo build() {
        return combo;
    }
}
