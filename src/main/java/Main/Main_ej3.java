package Main;

import ej3.Exportador;
import ej3.Report;
import ej3.ReportNoSobreescribir;

import java.io.File;

public class Main_ej3 {
    public static void main(String[] args) {
        File archivo = new File("reporte.txt");

        Exportador report = new Report("Se ñastimo un empleado");
        Exportador reportsob = new ReportNoSobreescribir(report);

        try {
            reportsob.export(archivo);
            reportsob.export(archivo);

        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("El archivo no puede ser escrito");
        }finally {
            archivo.delete();
        }
    }
}
