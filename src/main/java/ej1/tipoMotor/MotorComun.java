package ej1.tipoMotor;

import ej1.Motor;

public class MotorComun implements Motor {
    @Override
    public void arrancar() {
        System.out.println("Motor comun arranca");
    }

    @Override
    public void acelerar() {
        System.out.println("Motor comun acelera");
    }

    @Override
    public void apagar() {
        System.out.println("Motor comun se apaga");
    }
}
