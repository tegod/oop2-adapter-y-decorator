package ej3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Report implements Exportador {
    private String reporte;

    public Report(String reporte) {
        this.reporte = reporte;
    }

    public void export(File file) {
        if (file == null) {
            throw new IllegalArgumentException(
                    "File es NULL; no puedo exportar..."
            );
        }
        try(FileWriter fw = new FileWriter(file)) {

            fw.write(reporte);

        }catch(IOException e) {
            throw new RuntimeException("no se pudo guardar el reporte");
        }
    // Exportar el reporte a un archivo.
    }
}
