package ej4.Decorator;

import ej4.Combo;

public abstract class AdicionalesDecorator implements Combo {
    protected Combo combo;

    public AdicionalesDecorator(Combo combo) {
        this.combo = combo;
    }
}
