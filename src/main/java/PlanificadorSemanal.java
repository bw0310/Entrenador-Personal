import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PlanificadorSemanal {
    private static final String[] DIAS_SEMANA = {
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    private Rutina[] semana;

    public PlanificadorSemanal() {
        this.semana = new Rutina[DIAS_SEMANA.length];
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if (dia >= 0 && dia < semana.length) {
            semana[dia] = rutina;
        }
    }

    @Override
    public String toString() {
        int ancho = calcularAnchoColumna();
        String separador = "-".repeat(DIAS_SEMANA.length * (ancho + 1));
        StringBuilder tabla = new StringBuilder();

        tabla.append(separador).append("\n");
        for (String dia : DIAS_SEMANA) {
            agregarCelda(tabla, dia, ancho);
        }
        tabla.append("\n").append(separador).append("\n");

        for (Rutina rutina : semana) {
            String nombre = rutina == null ? "" : rutina.getNombre();
            agregarCelda(tabla, nombre, ancho);
        }
        tabla.append("\n").append(separador).append("\n\n");

        return tabla.toString();
    }

    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(nombreArchivo, StandardCharsets.UTF_8))) {
            for (int dia = 0; dia < DIAS_SEMANA.length; dia++) {
                String nombreRutina = semana[dia] == null
                        ? "Descanso"
                        : semana[dia].getNombre();
                escritor.write(DIAS_SEMANA[dia] + ": " + nombreRutina + "\n");
            }
        }
    }

    private int calcularAnchoColumna() {
        int ancho = 0;

        for (String dia : DIAS_SEMANA) {
            if (dia.length() > ancho) {
                ancho = dia.length();
            }
        }

        for (Rutina rutina : semana) {
            if (rutina != null && rutina.getNombre().length() > ancho) {
                ancho = rutina.getNombre().length();
            }
        }

        return ancho + 1;
    }

    private void agregarCelda(StringBuilder tabla, String texto, int ancho) {
        tabla.append(" ").append(texto);
        for (int espacio = texto.length(); espacio < ancho; espacio++) {
            tabla.append(" ");
        }
    }
}
