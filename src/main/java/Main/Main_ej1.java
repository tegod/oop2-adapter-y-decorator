package Main;

import ej1.Motor;
import ej1.MotorElectricoAdapter;
import ej1.tipoMotor.MotorComun;
import ej1.tipoMotor.MotorElectrico;

public class Main_ej1 {
    public static void main(String[] args) {
        Motor motor1 = new MotorComun();
        Motor motor2 = new MotorElectricoAdapter(new MotorElectrico());

        motor1.arrancar();
        motor1.acelerar();
        motor1.apagar();

        motor2.arrancar();
        motor2.acelerar();
        motor2.apagar();
    }
}
