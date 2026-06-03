package ej3;

import java.io.File;

public class ReportNoSobreescribir extends DecoradorReporte {

    public ReportNoSobreescribir(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void export(File file) {
        if(file.exists()) {
            throw new IllegalArgumentException("El archivo ya existe");
        }
        exportador.export(file);
    }
}
