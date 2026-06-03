package ej1.tipoMotor;

import ej1.Motor;

public class MotorEconomico implements Motor {
    @Override
    public void arrancar() {
        System.out.println("Motor economico arranca");
    }

    @Override
    public void acelerar() {
        System.out.println("Motor economico acelera");
    }

    @Override
    public void apagar() {
        System.out.println("Motor economico se apaga");
    }
}
