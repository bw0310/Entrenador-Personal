import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        this.planificador = new PlanificadorSemanal();
    }

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos,
                           int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);

        try {
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivoRutinas);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    private void menuPrincipal(Scanner scanner) {
        boolean salir = false;

        while (!salir) {
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();

            int opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 7);
            switch (opcion) {
                case 1:
                    agregarRutina(scanner);
                    break;
                case 2:
                    consultarRutina(scanner);
                    break;
                case 3:
                    planificarEntrenamientos(scanner);
                    break;
                case 4:
                    guardarRutinas(scanner);
                    break;
                case 5:
                    cargarRutinas(scanner);
                    break;
                case 6:
                    guardarPlanSemanal(scanner);
                    break;
                case 7:
                    salir = true;
                    break;
                default:
                    break;
            }
        }
    }

    private void agregarRutina(Scanner scanner) {
        String nombre = Utilidades.leerCadena(scanner, "Nombre de la rutina: ");
        Rutina rutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);

        System.out.println("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        String ejercicio = scanner.nextLine();
        while (!ejercicio.equalsIgnoreCase("fin")) {
            rutina.agregarEjercicio(ejercicio);
            ejercicio = scanner.nextLine();
        }

        System.out.println("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        String estiramiento = scanner.nextLine();
        while (!estiramiento.equalsIgnoreCase("fin")) {
            rutina.agregarEstiramiento(estiramiento);
            estiramiento = scanner.nextLine();
        }

        if (catalogo.agregarRutina(rutina)) {
            System.out.println("¡Rutina agregada exitosamente!");
        } else {
            System.out.println("No se pudo añadir la rutina.");
        }
    }

    private void consultarRutina(Scanner scanner) {
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null) {
            editarRutina(scanner, seleccionada);
        }
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        Rutina seleccionada = null;
        boolean terminado = false;

        while (!terminado) {
            String texto = Utilidades.leerCadena(
                    scanner, "Introduce el texto de la rutina a buscar (-FIN- para volver): ");

            if (texto.equalsIgnoreCase("-FIN-")) {
                terminado = true;
            } else {
                Rutina[] rutinas = catalogo.buscarRutinaPorNombre(texto);
                if (rutinas.length == 0) {
                    System.out.println("No se encontraron rutinas.");
                } else {
                    seleccionada = seleccionarRutina(scanner, rutinas);
                    terminado = true;
                }
            }
        }

        return seleccionada;
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        System.out.println(seleccionada.toString());
        System.out.println("1. Añadir ejercicio");
        System.out.println("2. Añadir estiramiento");
        System.out.println("3. Eliminar rutina");
        System.out.println("4. Volver");

        int opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 4);
        switch (opcion) {
            case 1:
                String ejercicio = Utilidades.leerCadena(scanner, "Introduce el ejercicio a añadir: ");
                seleccionada.agregarEjercicio(ejercicio);
                break;
            case 2:
                String estiramiento = Utilidades.leerCadena(scanner, "Introduce el estiramiento a añadir: ");
                seleccionada.agregarEstiramiento(estiramiento);
                break;
            case 3:
                catalogo.eliminarRutina(seleccionada);
                System.out.println("Rutina eliminada.");
                break;
            case 4:
                break;
            default:
                break;
        }
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        System.out.println("Rutinas encontradas:");
        for (int i = 0; i < rutinas.length; i++) {
            System.out.println((i + 1) + ". " + rutinas[i].getNombre());
        }

        int opcion = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, rutinas.length);
        return rutinas[opcion - 1];
    }

    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.print(planificador.toString());

        int dia = Utilidades.leerDiaDeLaSemana(
                scanner, "Introduce el día de la semana (L, M, X, J, V, S, D): ");
        Rutina seleccionada = buscarRutinaPorNombre(scanner);

        if (seleccionada != null) {
            planificador.agregarEntrenamiento(dia, seleccionada);
            System.out.println("Rutina planificada para " + Utilidades.posicionADiaSemana(dia));
        }
    }

    private void guardarRutinas(Scanner scanner) {
        String nombreArchivo = Utilidades.leerCadena(
                scanner, "Introduce el nombre del archivo donde guardar las rutinas: ");
        try {
            catalogo.guardarRutinasEnArchivo(nombreArchivo);
            System.out.println("Rutinas guardadas en " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }

    private void cargarRutinas(Scanner scanner) {
        String nombreArchivo = Utilidades.leerCadena(
                scanner, "Introduce la ruta del archivo de donde cargar las rutinas: ");
        try {
            catalogo.cargarRutinasDeArchivo(nombreArchivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo.");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        String nombreArchivo = Utilidades.leerCadena(
                scanner, "Introduce el nombre del archivo donde guardar el plan semanal: ");
        try {
            planificador.guardarPlanEnArchivo(nombreArchivo);
            System.out.println("Plan semanal guardado en " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}
