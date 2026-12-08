import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class CatalogoDeRutinas {
private final int maxRutinasEnCatalogo;
private int numRutinasEnCatalogo=0;
private Rutina[] rutinasEnCatalogo;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.maxRutinasEnCatalogo=maxRutinasEnCatalogo;// Inicialización del catálogo de rutinas
        this.rutinasEnCatalogo=new Rutina[maxRutinasEnCatalogo];
    }

    public boolean agregarRutina(Rutina rutina) {
        boolean agregada = false;

        if (rutina != null) {
            if (catalogoCompleto()) {
                System.out.println("No se pueden añadir más rutinas.");
            } else {
                rutinasEnCatalogo[numRutinasEnCatalogo] = rutina;
                numRutinasEnCatalogo++;
                agregada = true;
            }
        }

        return agregada;
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        String busqueda = texto.toLowerCase();
        int cantidad = 0;

        for (int i = 0; i < numRutinasEnCatalogo; i++) {
            String nombre = rutinasEnCatalogo[i].getNombre().toLowerCase();
            if (nombre.contains(busqueda)) {
                cantidad++;
            }
        }

        Rutina[] resultados = new Rutina[cantidad];
        int posicion = 0;

        for (int i = 0; i < numRutinasEnCatalogo; i++) {
            String nombre = rutinasEnCatalogo[i].getNombre().toLowerCase();
            if (nombre.contains(busqueda)) {
                resultados[posicion] = rutinasEnCatalogo[i];
                posicion++;
            }
        }
         // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        return resultados; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        try (FileWriter fw = new FileWriter(nombreArchivo, StandardCharsets.UTF_8)) {
            for (int i = 0; i < numRutinasEnCatalogo; i++) {
                fw.write(rutinasEnCatalogo[i].toRawString());
            }
        }
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        try (BufferedReader br = new BufferedReader(
                new FileReader(nombreArchivo, StandardCharsets.UTF_8))) {
            Rutina actual = null;
            boolean leyendoEstiramientos = false;
            String linea;

            while (!catalogoCompleto() && (linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }

                if (actual == null) {
                    actual = new Rutina(linea, maxEjercicios, maxEstiramientos);
                } else if (linea.equals("ESTIRAMIENTOS")) {
                    leyendoEstiramientos = true;
                } else if (linea.equals("=====")) {
                    agregarRutina(actual);
                    actual = null;
                    leyendoEstiramientos = false;
                } else if (leyendoEstiramientos) {
                    actual.agregarEstiramiento(linea);
                } else {
                    actual.agregarEjercicio(linea);
                }
            }
        }
    }

    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
        return numRutinas() >= maxRutinasEnCatalogo;
    }

    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return numRutinasEnCatalogo; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
    }

    public void eliminarRutina(Rutina seleccionada) {
        int indice = -1;

        for (int i = 0; i < numRutinasEnCatalogo; i++) {
            if (rutinasEnCatalogo[i] == seleccionada) {
                indice = i;
                break;
            }
        }

        if (indice != -1) {
            for (int i = indice; i < numRutinasEnCatalogo - 1; i++) {
                rutinasEnCatalogo[i] = rutinasEnCatalogo[i + 1];
            }

            numRutinasEnCatalogo--;
            rutinasEnCatalogo[numRutinasEnCatalogo] = null;
        }
        // Elimina una rutina del catálogo
    }
}
